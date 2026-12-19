package band.kessoku.okologistik.api.ref;

import net.minecraft.data.tags.TagAppender;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public interface RefTag<T> {

    TagKey<T> get();

    default String namespace() {
        return "c";
    }

    String path();

    default Identifier id() {
        return Identifier.fromNamespaceAndPath(namespace(), path());
    }

    default void register(TagAppender<T> tag) {
        throw new UnsupportedOperationException("Not implemented");
    }

    default void registerItemTag(TagAppender<Item> tag) {
        throw new UnsupportedOperationException("Not implemented");
    }

    default void registerBlockTag(TagAppender<Block> tag) {
        throw new UnsupportedOperationException("Not implemented");
    }

}
