package band.kessoku.okologistik.api.ref;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;

public interface RefTag<T> {

    TagKey<T> get();

    default String namespace() {
        return "c";
    }

    String path();

    default Identifier id() {
        return Identifier.fromNamespaceAndPath(namespace(), path());
    }

    default void register(HolderLookup.@NotNull Provider provider, TagAppender<T> tag) {
        throw new UnsupportedOperationException("Not implemented");
    }

    default void registerItemTag(HolderLookup.@NotNull Provider provider, TagAppender<Item> tag) {
        throw new UnsupportedOperationException("Not implemented");
    }

    default void registerBlockTag(HolderLookup.@NotNull Provider provider, TagAppender<Block> tag) {
        throw new UnsupportedOperationException("Not implemented");
    }

}
