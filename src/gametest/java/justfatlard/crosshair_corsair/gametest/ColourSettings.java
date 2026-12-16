package justfatlard.crosshair_corsair.gametest;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;
import justfatlard.crosshair_corsair.CorsairConfig;
import justfatlard.crosshair_corsair.Main;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.loader.api.FabricLoader;

/**
 * With Pandorical, the four colours are colour settings on the mod's page, and a colour given there
 * is the one the mod draws with. Without Pandorical there is no page, and nothing to check: its own
 * runs skip this, and a run with Pandorical added (mc-smoke's client) checks it.
 */
public final class ColourSettings implements FabricClientGameTest {

	@Override
	public void runTest(ClientGameTestContext context) {
		if (!FabricLoader.getInstance().isModLoaded("pandorical")) {
			System.out.println("[crosshair-corsair test] ColourSettings skipped: no Pandorical, so no settings page");
			return;
		}
		context.runOnClient(client -> {
			var group = justfatlard.pandorical.client.settings.ClientSettings.INSTANCE.groupOf(Main.MOD_ID);
			if (group == null) throw new AssertionError("Crosshair Corsair has no page in Pandorical's settings");
			Map<String, Supplier<String>> stored = new LinkedHashMap<>();
			stored.put("crosshairColor", () -> CorsairConfig.get().crosshair.color);
			stored.put("outlineColor", () -> CorsairConfig.get().selectionBox.color);
			stored.put("reachGhostColor", () -> CorsairConfig.get().reacharound.ghostColor);
			stored.put("reachBlockedColor", () -> CorsairConfig.get().reacharound.blockedColor);
			for (var entry : stored.entrySet()) {
				var setting = group.items().stream().filter(s -> s.key.equals(entry.getKey())).findFirst()
					.orElseThrow(() -> new AssertionError("no " + entry.getKey() + " on the settings page"));
				if (!setting.kind.equals("color")) {
					throw new AssertionError(entry.getKey() + " is a " + setting.kind + " setting, not a colour");
				}
				String was = entry.getValue().get();
				// Client settings travel as #AARRGGBB; the screen shows six digits for one without alpha.
				Integer shown = justfatlard.pandorical.settings.Colors.parse(setting.value(), true);
				if (shown == null || (shown & 0xFFFFFF) != (CorsairConfig.rgb(was) & 0xFFFFFF)) {
					throw new AssertionError(entry.getKey() + " shows " + setting.value() + " for the stored " + was);
				}
				String refused = setting.offer("#12ab34");
				if (refused != null) throw new AssertionError(entry.getKey() + " refused #12ab34: " + refused);
				if (!"#12AB34".equals(entry.getValue().get())) {
					throw new AssertionError(entry.getKey() + " set to #12ab34 stored " + entry.getValue().get());
				}
				if (setting.offer("not a colour") == null) {
					throw new AssertionError(entry.getKey() + " took \"not a colour\"");
				}
				setting.offer(was);
			}
		});
		System.out.println("[crosshair-corsair test] ColourSettings passed");
	}
}
