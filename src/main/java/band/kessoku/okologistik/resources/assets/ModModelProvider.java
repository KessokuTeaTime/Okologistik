package band.kessoku.okologistik.resources.assets;

import band.kessoku.okologistik.Okologistik;
import band.kessoku.okologistik.api.ref.Ref;
import band.kessoku.okologistik.common.blocks.CrystalBlocks;
import band.kessoku.okologistik.common.items.Crystals;
import band.kessoku.okologistik.common.items.MiscItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.data.PackOutput;
import org.jetbrains.annotations.NotNull;

public final class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, Okologistik.MOD_ID);
    }

    @Override
    protected void registerModels(@NotNull BlockModelGenerators blockModels, @NotNull ItemModelGenerators itemModels) {
        registerRefs(Crystals.values(), blockModels, itemModels);
        registerRefs(MiscItems.values(), blockModels, itemModels);

        registerRefs(CrystalBlocks.values(), blockModels, itemModels);
    }

    private void registerRefs(Ref<?, ?>[] refs, BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        for (Ref<?, ?> ref : refs) {
            ref.addModel(this, blockModels, itemModels);
        }
    }
}
