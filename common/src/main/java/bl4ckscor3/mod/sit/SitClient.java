package bl4ckscor3.mod.sit;

import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.NoopRenderer;

public class SitClient {
	private static ClientPlatform platform;

	@SuppressWarnings("rawtypes")
	public synchronized static void initialize(ClientPlatform platform) {
		if (SitClient.platform != null) {
			throw new IllegalArgumentException(Sit.MODID + " client platform has already been initialized");
		}

		SitClient.platform = platform;
		platform.register(ClientRegistries.ENTITY_RENDERER, () -> (EntityRendererProvider) NoopRenderer::new, "entity_sit");
	}

	public static ClientPlatform platform() {
		return platform;
	}
}
