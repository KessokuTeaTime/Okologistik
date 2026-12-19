package band.kessoku.okologistik.common.items;

import band.kessoku.okologistik.api.ref.Ref;
import band.kessoku.okologistik.utils.RegistryUtils;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    private static final DeferredRegister<Item> ITEMS = RegistryUtils.create(DeferredRegister::createItems);

    public static void register(IEventBus eventBus) {
        registerRefs(Crystals.values());
        ITEMS.register(eventBus);
    }

    public static <T extends Item> void registerRefs(Ref<Item, T>[] refs) {
        for (Ref<Item, T> ref : refs) {
            ref.register(ITEMS);
        }
    }

}
