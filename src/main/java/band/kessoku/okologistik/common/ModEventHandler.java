package band.kessoku.okologistik.common;

import band.kessoku.okologistik.Okologistik;
import band.kessoku.okologistik.common.items.Crystals;
import band.kessoku.okologistik.resources.assets.ModLanguageProvider;
import band.kessoku.okologistik.resources.assets.ModModelProvider;
import band.kessoku.okologistik.resources.data.ModBlockTagsProvider;
import band.kessoku.okologistik.resources.data.ModItemTagsProvider;
import band.kessoku.okologistik.resources.data.ModRecipesProvider;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

@EventBusSubscriber(modid = Okologistik.MOD_ID)
public class ModEventHandler {

    @SubscribeEvent
    public static void gatherClientData(final GatherDataEvent.Client event) {
        event.createProvider(ModLanguageProvider::new);
        event.createProvider(ModModelProvider::new);
    }

    @SubscribeEvent
    public static void gatherServerData(final GatherDataEvent.Client event) {
        event.createProvider(ModItemTagsProvider::new);
        event.createProvider(ModBlockTagsProvider::new);
        event.createProvider(ModRecipesProvider.Runner::new);
    }

    @SubscribeEvent
    public static void buildContents(final BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            for (Crystals value : Crystals.values()) {
                value.toolSetCollection().acceptToolTab(event);
            }
        } else if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            for (Crystals value : Crystals.values()) {
                value.toolSetCollection().acceptWeaponTab(event);
            }
        }
    }

}
