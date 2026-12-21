package band.kessoku.okologistik.common.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class LaserDrillConfig extends AbstractModConfig {

    public final ModConfigSpec.BooleanValue enableLaserDrill;

    LaserDrillConfig(ModConfigSpec.Builder builder) {
        super(builder, "laser_drill");
        this.enableLaserDrill = builder.define("enable_laser_drill", true);
    }

}
