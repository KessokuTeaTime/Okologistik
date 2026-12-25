package band.kessoku.okologistik.api.item;

import band.kessoku.okologistik.api.ref.ItemLikeRef;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

public interface ModItemRef extends ItemLikeRef<Item, ModItem> {

    void register(@NotNull DeferredRegister.Items items);

    @Override
    default void register(DeferredRegister<Item> deferredRegister) {
        register((DeferredRegister.Items) deferredRegister);
    }
}
