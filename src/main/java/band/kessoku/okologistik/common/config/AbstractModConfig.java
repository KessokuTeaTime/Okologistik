package band.kessoku.okologistik.common.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public abstract class AbstractModConfig {
    protected final ModConfigSpec.Builder builder;

    AbstractModConfig(ModConfigSpec.Builder builder, String name) {
        this.builder = builder;
        builder.push(name);
    }

    void pop() {
        builder.pop();
    }

}
