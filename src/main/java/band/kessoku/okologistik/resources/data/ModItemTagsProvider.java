package band.kessoku.okologistik.resources.data;

import band.kessoku.okologistik.Okologistik;
import band.kessoku.okologistik.api.ref.RefTag;
import band.kessoku.okologistik.common.items.Crystals;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {
    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Okologistik.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        addRefTags(Crystals.Tags.values());
    }

    private void addRefTags(RefTag<Item>[] values) {
        try {
            for (RefTag<Item> tag : values) {
                tag.registerItemTag(this.tag(tag.get()));
            }
        } catch (UnsupportedOperationException e) {
            Okologistik.LOGGER.warn("Failed to register item tags");
        }
    }
}
