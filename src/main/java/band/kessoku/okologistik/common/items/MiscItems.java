package band.kessoku.okologistik.common.items;

import band.kessoku.okologistik.api.ref.ItemLikeRef;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public enum MiscItems implements ItemLikeRef<Item, Item> {
    RECORD_KEY;

    @Override
    public DeferredHolder<Item, Item> get() {
        return null;
    }

    @Override
    public void register(DeferredRegister<Item> deferredRegister) {

    }
}
