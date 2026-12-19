package band.kessoku.okologistik.common;

import band.kessoku.okologistik.Okologistik;
import band.kessoku.okologistik.resources.assets.ModLanguageProvider;
import band.kessoku.okologistik.resources.assets.ModModelProvider;
import band.kessoku.okologistik.resources.data.ModBlockTagsProvider;
import band.kessoku.okologistik.resources.data.ModItemTagsProvider;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = Okologistik.MOD_ID)
public class ModEventHandler {

    @SubscribeEvent
    public static void gatherData(final GatherDataEvent event) {
        event.createProvider(ModLanguageProvider::new);
        event.createProvider(ModModelProvider::new);

        event.createProvider(ModItemTagsProvider::new);
        event.createProvider(ModBlockTagsProvider::new);
    }

}
