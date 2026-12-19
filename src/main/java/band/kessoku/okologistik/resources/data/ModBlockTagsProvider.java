package band.kessoku.okologistik.resources.data;

import band.kessoku.okologistik.Okologistik;
import band.kessoku.okologistik.api.ref.RefTag;
import band.kessoku.okologistik.common.blocks.CrystalBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public final class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Okologistik.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        addRefTags(CrystalBlocks.Tags.values());
    }

    private void addRefTags(RefTag<Block>[] values) {
        for (RefTag<Block> tag : values) {
            tag.registerBlockTag(this.tag(tag.get()));
        }
    }
}
