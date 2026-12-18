package justfatlard.crosshair_corsair.gametest;

import com.mojang.blaze3d.platform.NativeImage;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import justfatlard.crosshair_corsair.CorsairConfig;
import justfatlard.crosshair_corsair.reach.Reacharound;
import justfatlard.pandorical.gametest.Smoke;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestServerConnection;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestServerContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;
import net.fabricmc.fabric.api.client.gametest.v1.screenshot.TestScreenshotOptions;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.HitResult;

/**
 * Off the end of a bridge, looking ahead into air, the outline of where the next block goes is on
 * the screen. The frame it matters in is exactly the one with no block under the crosshair, which
 * is the frame vanilla skips its own outline pass in.
 *
 * <p>Read off the picture rather than counted in the code: the ghost is drawn in a magenta found
 * nowhere else in a superflat world, and a frame with the ghost turned off is the control that the
 * colour is the ghost's and not the scenery's.
 */
public final class ReacharoundGhost implements FabricClientGameTest {
	private static final String MAGENTA = "#FF00FF";

	@Override
	public void runTest(ClientGameTestContext context) {
		if (!Smoke.full()) return;

		CorsairConfig config = CorsairConfig.get();
		String colour = config.reacharound.ghostColor;
		int alpha = config.reacharound.ghostAlpha;
		boolean show = config.reacharound.showGhost;
		float width = config.selectionBox.lineWidth;

		try (TestSingleplayerContext world = context.worldBuilder().create()) {
			TestServerContext server = world.getServer();
			TestServerConnection connection = world.getConnection();
			connection.waitForChunksRender();

			BlockPos end = server.computeOnServer(s -> {
				ServerLevel level = s.overworld();
				var player = connection.getServerPlayer();
				BlockPos last = player.blockPosition().above(20);
				for (int back = 0; back < 6; back++) {
					level.setBlockAndUpdate(last.north(back), Blocks.COBBLESTONE.defaultBlockState());
				}
				player.getInventory().setItem(0, new ItemStack(Items.COBBLESTONE, 16));
				player.getInventory().setSelectedSlot(0);
				return last;
			});
			server.runCommand("gamemode survival @a");
			server.runCommand("tp @a %.2f %d %.2f 0 62".formatted(end.getX() + 0.5, end.getY() + 1, end.getZ() + 0.75));
			connection.waitForClientboundPackets();
			context.waitTicks(20);

			context.runOnClient(client -> {
				if (client.gui.hud.isHidden()) client.gui.hud.toggle();
				client.gui.toastManager().clear();
				if (client.hitResult == null || client.hitResult.getType() != HitResult.Type.MISS) {
					throw new AssertionError("the crosshair is on " + client.hitResult + ", not on air");
				}
				if (Reacharound.find(client) == null) {
					throw new AssertionError("no reacharound off the end of the bridge, so no ghost to look for");
				}
			});

			context.runOnClient(client -> style(MAGENTA, 255, true, 8.0F));
			int withGhost = magentaPixels(context, "reacharound_ghost_on");
			context.runOnClient(client -> style(MAGENTA, 255, false, 8.0F));
			int withoutGhost = magentaPixels(context, "reacharound_ghost_off");

			if (withoutGhost > 20) {
				throw new AssertionError("the frame has " + withoutGhost + " magenta pixels with the ghost off, so the colour proves nothing");
			}
			if (withGhost < 200) {
				throw new AssertionError("the reacharound ghost is not on the screen: " + withGhost
					+ " magenta pixels with it on, " + withoutGhost + " with it off");
			}
			System.out.println("[crosshair-corsair test] ReacharoundGhost passed: " + withGhost
				+ " ghost pixels, " + withoutGhost + " without");
		} finally {
			context.runOnClient(client -> style(colour, alpha, show, width));
		}
		context.waitTicks(10);
	}

	private static void style(String colour, int alpha, boolean show, float width) {
		CorsairConfig config = CorsairConfig.get();
		config.reacharound.ghostColor = colour;
		config.reacharound.ghostAlpha = alpha;
		config.reacharound.showGhost = show;
		config.selectionBox.lineWidth = width;
		CorsairConfig.save();
	}

	private static int magentaPixels(ClientGameTestContext context, String name) {
		context.waitTicks(5);
		Path shot = context.takeScreenshot(TestScreenshotOptions.of(name));
		try (InputStream in = Files.newInputStream(shot); NativeImage image = NativeImage.read(in)) {
			int count = 0;
			for (int y = 0; y < image.getHeight(); y++) {
				for (int x = 0; x < image.getWidth(); x++) {
					int argb = image.getPixel(x, y);
					int r = (argb >> 16) & 0xFF, g = (argb >> 8) & 0xFF, b = argb & 0xFF;
					if (r > 200 && b > 200 && g < 80) count++;
				}
			}
			return count;
		} catch (java.io.IOException e) {
			throw new AssertionError("could not read the screenshot " + shot, e);
		}
	}
}
