package justfatlard.crosshair_corsair.gametest;

import justfatlard.pandorical.gametest.Pictures;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestServerConnection;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestServerContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

/**
 * The picture for the readme: standing at the end of a bridge with blocks in hand, looking ahead
 * into empty air, the outline shows where the next block will go and the crosshair says it goes at
 * your feet.
 */
public final class Showcase implements FabricClientGameTest {
	private static final long SEED = 20261218L;

	@Override
	public void runTest(ClientGameTestContext context) {
		// Only a picture comes of this, so without -Ppictures its world is not built at all.
		if (!Pictures.wanted()) return;
		try (TestSingleplayerContext world = Pictures.world(context, SEED)) {
			TestServerContext server = world.getServer();
			TestServerConnection connection = world.getConnection();
			Pictures.stage(context, server, Pictures.MORNING);

			BlockPos lawn = server.computeOnServer(s -> {
				BlockPos spawn = connection.getServerPlayer().blockPosition();
				BlockPos flat = Pictures.flattest(s.overworld(), spawn, "minecraft:plains", 600, 16);
				return flat == null ? spawn : flat;
			});
			Pictures.look(server, Vec3.atBottomCenterOf(lawn).add(0, 8, -8), Vec3.atBottomCenterOf(lawn));
			Pictures.settle(context, connection);

			// A bridge of cobblestone run out south over the grass, six up.
			BlockPos end = server.computeOnServer(s -> {
				ServerLevel level = s.overworld();
				BlockPos ground = Pictures.ground(level, lawn.getX(), lawn.getZ());
				Pictures.clearAround(level, ground, 12, 14);
				BlockPos last = ground.above(6);
				for (int back = 0; back < 10; back++) {
					level.setBlockAndUpdate(last.north(back), Blocks.COBBLESTONE.defaultBlockState());
				}
				return last;
			});
			server.runCommand("gamemode survival @a");
			server.runOnServer(s -> {
				var player = connection.getServerPlayer();
				player.getInventory().setItem(0, new ItemStack(Items.COBBLESTONE, 48));
				player.getInventory().setSelectedSlot(0);
			});
			// On the last block, near its south edge, looking south and steeply down into the air past it:
			// steep enough that the outline in front of the last block is in the frame, and still on
			// nothing within reach, the ground being six blocks down.
			server.runCommand("tp @a %.2f %d %.2f 0 62".formatted(end.getX() + 0.5, end.getY() + 1, end.getZ() + 0.75));
			context.waitTicks(20);
			context.runOnClient(client -> {
				if (client.gui.hud.isHidden()) client.gui.hud.toggle();
				// The blocks given above pop a recipe toast and an advancement over the corner of the shot.
				client.gui.toastManager().clear();
				if (justfatlard.crosshair_corsair.reach.Reacharound.find(client) == null) {
					throw new AssertionError("no reacharound off the end of the bridge, so there is no outline to show");
				}
			});
			Pictures.shoot(context, connection, "bridging");
		}
	}
}
