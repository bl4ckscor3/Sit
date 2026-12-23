package bl4ckscor3.mod.sit;

import java.util.function.Supplier;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;

public interface ClientPlatform {
	<R> void register(ResourceKey<? extends Registry<R>> registryKey, Supplier<? extends R> entry, String path);
}
