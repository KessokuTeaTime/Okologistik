package band.kessoku.okologistik.common.config;

import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

import java.util.function.Function;

public final class ModConfigHolder {
    public static final ModConfigHolder CONFIG;
    public static final ModConfigSpec CONFIG_SPEC;

    private final ModConfigSpec.Builder builder;

    public final LaserDrillConfig laserDrillConfig;

    private ModConfigHolder(ModConfigSpec.Builder builder) {
        this.builder = builder;
        builder.push("general");
        this.laserDrillConfig = registerModConfig(LaserDrillConfig::new);
        builder.pop();
    }

    private <T extends AbstractModConfig> T registerModConfig(Function<ModConfigSpec.Builder, T> constructor) {
        final T config = constructor.apply(builder);
        config.pop();
        return config;
    }

    static {
        final Pair<ModConfigHolder, ModConfigSpec> pair =
                new ModConfigSpec.Builder().configure(ModConfigHolder::new);
        CONFIG = pair.getKey();
        CONFIG_SPEC = pair.getRight();
    }

}
