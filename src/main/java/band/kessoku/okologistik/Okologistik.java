package band.kessoku.okologistik;

import band.kessoku.okologistik.common.blocks.ModBlocks;
import band.kessoku.okologistik.common.config.ModConfigHolder;
import band.kessoku.okologistik.common.items.ModItems;
import com.mojang.logging.LogUtils;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import org.slf4j.Logger;

@Mod(Okologistik.MOD_ID)
public class Okologistik {
    public static final String MOD_ID = "okologistik";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Okologistik(IEventBus eventBus, ModContainer modContainer, Dist dist) {
        modContainer.registerConfig(ModConfig.Type.COMMON, ModConfigHolder.CONFIG_SPEC);
        modContainer.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);

        ModBlocks.register(eventBus);
        ModItems.register(eventBus);

    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

}
