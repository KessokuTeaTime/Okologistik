package band.kessoku.okologistik.utils;

import band.kessoku.okologistik.Okologistik;
import net.minecraft.core.Registry;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public final class RegistryUtils {

    public static <T> DeferredRegister<T> create(Function<String, DeferredRegister<T>> constructor) {
        return constructor.apply(Okologistik.MOD_ID);
    }

    public static <T> DeferredRegister<T> create(Registry<T> registry) {
        return DeferredRegister.create(registry, Okologistik.MOD_ID);
    }

}
