package band.kessoku.okologistik;

import band.kessoku.okologistik.common.blocks.ModBlocks;
import band.kessoku.okologistik.common.items.ModItems;
import com.mojang.logging.LogUtils;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(Okologistik.MOD_ID)
public class Okologistik {
    public static final String MOD_ID = "okologistik";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Okologistik(IEventBus eventBus, ModContainer modContainer, Dist dist) {
        ModItems.register(eventBus);
        ModBlocks.register(eventBus);
    }

}
