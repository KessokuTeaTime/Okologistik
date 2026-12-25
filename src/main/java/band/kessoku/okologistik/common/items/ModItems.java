package band.kessoku.okologistik.common.items;

import band.kessoku.okologistik.Okologistik;
import band.kessoku.okologistik.api.ref.ItemLikeRef;
import band.kessoku.okologistik.api.ref.Ref;
import band.kessoku.okologistik.common.blocks.CrystalBlocks;
import band.kessoku.okologistik.utils.RegistryUtils;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    private static final DeferredRegister<Item> ITEMS = RegistryUtils.create(DeferredRegister::createItems);
    private static final DeferredRegister<CreativeModeTab> TABS = RegistryUtils.create(BuiltInRegistries.CREATIVE_MODE_TAB);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TAB = TABS.register(
            Okologistik.MOD_ID,
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.okologistik"))
                    .icon(() -> Crystals.ERIS.get().get().getDefaultInstance())
                    .displayItems(ModItems::displayItems)
                    .build()
    );

    private static void displayItems(CreativeModeTab.ItemDisplayParameters param, CreativeModeTab.Output output) {
        acceptRefs(Crystals.values(), output);
        acceptRefs(CrystalBlocks.values(), output);
        for (Crystals crystal : Crystals.values()) {
            var tools = crystal.toolSetCollection();
            tools.acceptToolTab(output);
            tools.acceptWeaponTab(output);
        }
    }

    private static <T extends ItemLike, R extends T> void acceptRefs(ItemLikeRef<T, R>[] values, CreativeModeTab.Output output) {
        for (Ref<T, R> value : values) {
            output.accept(value.get().get());
        }
    }

    public static void register(IEventBus eventBus) {
        registerRefs(Crystals.values());
        registerRefs(MiscItems.values());

        for (CrystalBlocks value : CrystalBlocks.values()) {
            value.registerBlockItem(ITEMS);
        }

        ITEMS.register(eventBus);
        TABS.register(eventBus);
    }

    private static <T extends Item> void registerRefs(Ref<Item, T>[] refs) {
        for (Ref<Item, T> ref : refs) {
            ref.register(ITEMS);
        }
    }

}
