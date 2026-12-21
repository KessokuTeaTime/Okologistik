package band.kessoku.okologistik.common.items.misc;

import band.kessoku.okologistik.Okologistik;
import band.kessoku.okologistik.api.ref.RefTag;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.references.ItemIds;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import org.jetbrains.annotations.NotNull;

public class RecordKeyItem extends Item {
    public RecordKeyItem() {
        super(new Item.Properties()
                .stacksTo(1)
                .fireResistant()
                .rarity(Rarity.UNCOMMON)
                .durability(10)
        );
    }

    public enum RecordItemTag implements RefTag<Item> {
        RECORD_ITEMS;

        @Override
        public TagKey<Item> get() {
            return TagKey.create(Registries.ITEM, id());
        }

        @Override
        public String namespace() {
            return Okologistik.MOD_ID;
        }

        @Override
        public String path() {
            return "record_items";
        }

        @Override
        public void registerItemTag(HolderLookup.@NotNull Provider provider, TagAppender<Item> tag) {
            tag.add(ItemIds.SLIME_BALL, ItemIds.HONEYCOMB);
        }
    }
}
