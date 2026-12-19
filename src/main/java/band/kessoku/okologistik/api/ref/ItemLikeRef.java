package band.kessoku.okologistik.api.ref;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.NotNull;

public interface ItemLikeRef<R extends ItemLike, T extends R> extends Ref<R, T>, ItemLike {

    @Override
    default @NotNull Item asItem() {
        return get().get().asItem();
    }
}
