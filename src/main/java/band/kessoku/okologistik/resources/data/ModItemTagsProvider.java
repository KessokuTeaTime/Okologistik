package band.kessoku.okologistik.resources.data;

import band.kessoku.okologistik.Okologistik;
import band.kessoku.okologistik.api.ref.RefTag;
import band.kessoku.okologistik.common.items.Crystals;
import band.kessoku.okologistik.common.items.misc.RecordKeyItem;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public final class ModItemTagsProvider extends ItemTagsProvider {
    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Okologistik.MOD_ID);
    }

    private HolderLookup.Provider provider;

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        this.provider = provider;
        addRefTags(Crystals.Tags.values());
        addRefTags(RecordKeyItem.RecordItemTag.values());
    }

    private void addRefTags(RefTag<Item>[] values) {
        for (RefTag<Item> tag : values) {
            tag.registerItemTag(provider, this.tag(tag.get()));
        }
    }
}
