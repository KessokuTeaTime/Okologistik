package band.kessoku.okologistik.common.blocks;

import band.kessoku.okologistik.api.ref.ItemLikeRef;
import band.kessoku.okologistik.api.ref.RefTag;
import band.kessoku.okologistik.common.items.Crystals;
import band.kessoku.okologistik.utils.NameUtils;
import band.kessoku.okologistik.utils.RecipeUtils;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

public enum CrystalBlocks implements ItemLikeRef<Block, Block> {
    CERES(Crystals.Tags.CERES),
    HAUMEA(Crystals.Tags.HAUMEA),
    QUAOAR(Crystals.Tags.QUAOAR),
    ORCUS(Crystals.Tags.ORCUS),
    ERIS(Crystals.Tags.ERIS);

    private DeferredBlock<Block> deferredBlock;
    private DeferredItem<BlockItem> deferredBlockItem;

    private final Crystals.Tags tag;

    CrystalBlocks(Crystals.Tags tag) {
        this.tag = tag;
    }

    @Override
    public DeferredHolder<Block, Block> get() {
        return deferredBlock;
    }

    @Override
    public void register(DeferredRegister<Block> deferredRegister) {
        this.deferredBlock = ((DeferredRegister.Blocks) deferredRegister).registerSimpleBlock(this.name().toLowerCase() + "ite_crystal_block");
    }

    public DeferredHolder<Item, BlockItem> getBlockItem() {
        return deferredBlockItem;
    }

    public void registerBlockItem(DeferredRegister<Item> deferredRegister) {
        this.deferredBlockItem = ((DeferredRegister.Items) deferredRegister).registerSimpleBlockItem(this.name().toLowerCase() + "ite_crystal_block", deferredBlock);
    }

    @Override
    public @NotNull String getLocalizedName() {
        return NameUtils.refNameToLocalizedName(name() + "ITE_CRYSTAL_BLOCK");
    }

    @Override
    public void addLocalization(LanguageProvider languageProvider) {
        languageProvider.addBlock(get(), getLocalizedName());
    }

    @Override
    public void addModel(ModelProvider provider, BlockModelGenerators blockModelGenerators, ItemModelGenerators itemModelGenerators) {
        blockModelGenerators.createTrivialBlock(get().get(), TexturedModel.CUBE);
    }

    @Override
    public void addRecipe(HolderLookup.Provider provider, RecipeOutput output) {
        final HolderLookup.RegistryLookup<Item> items = provider.lookupOrThrow(Registries.ITEM);
        ShapedRecipeBuilder.shaped(items, RecipeCategory.BUILDING_BLOCKS, this)
                .pattern("XXX")
                .pattern("XXX")
                .pattern("XXX")
                .define('X', tag.get())
                .unlockedBy("has_" + get().getId().getPath(), RecipeUtils.has(items, tag.get()))
                .save(output);
    }

    public enum Tags implements RefTag<Block> {
        CERES(CrystalBlocks.CERES), HAUMEA(CrystalBlocks.HAUMEA), QUAOAR(CrystalBlocks.QUAOAR), ORCUS(CrystalBlocks.ORCUS), ERIS(CrystalBlocks.ERIS);

        private final CrystalBlocks crystalBlock;

        Tags(CrystalBlocks crystalBlock) {
            this.crystalBlock = crystalBlock;
        }

        @Override
        public TagKey<Block> get() {
            return TagKey.create(Registries.BLOCK, id());
        }

        @Override
        public String path() {
            return "storage_blocks/" + name().toLowerCase() + "ite";
        }

        @Override
        public void registerBlockTag(TagAppender<Block> tag) {
            tag.add(crystalBlock.get().getKey());
        }
    }
}
