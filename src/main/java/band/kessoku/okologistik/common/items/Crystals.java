package band.kessoku.okologistik.common.items;

import band.kessoku.okologistik.api.item.ToolSetCollection;
import band.kessoku.okologistik.api.ref.ItemLikeRef;
import band.kessoku.okologistik.api.ref.Ref;
import band.kessoku.okologistik.api.ref.RefTag;
import band.kessoku.okologistik.common.items.tool.ModToolMaterial;
import band.kessoku.okologistik.utils.NameUtils;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

public enum Crystals implements ItemLikeRef<Item, Item> {
    CERES(ModToolMaterial.CERESITE),
    HAUMEA(ModToolMaterial.HAUMEAITE),
    QUAOAR(ModToolMaterial.QUAOARITE),
    ORCUS(ModToolMaterial.ORCUSITE),
    ERIS(ModToolMaterial.ERISITE);

    private final ToolSetCollection toolSetCollection;

    Crystals(ToolMaterial material) {
        this.toolSetCollection = new ToolSetCollection(this.name().toLowerCase() + "ite", material);
    }

    private DeferredItem<Item> deferredItem;

    @Override
    public DeferredHolder<Item, Item> get() {
        return deferredItem;
    }

    @Override
    public void register(DeferredRegister<Item> deferredRegister) {
        this.deferredItem = ((DeferredRegister.Items) deferredRegister).registerSimpleItem(this.name().toLowerCase() + "ite_crystal");
        toolSetCollection.register(((DeferredRegister.Items) deferredRegister));
    }

    @Override
    public @NotNull String getLocalizedName() {
        return NameUtils.refNameToLocalizedName(name() + "ITE_CRYSTAL");
    }

    @Override
    public void addLocalization(LanguageProvider languageProvider) {
        languageProvider.addItem(get(), getLocalizedName());
        toolSetCollection.registerLocalizations(languageProvider);
    }

    @Override
    public void addModel(ModelProvider provider, BlockModelGenerators blockModelGenerators, ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(get().get(), ModelTemplates.FLAT_ITEM);
        toolSetCollection.registerModels(itemModelGenerators);
    }

    public ToolSetCollection toolSetCollection() {
        return toolSetCollection;
    }

    public enum Tags implements RefTag<Item> {
        CERES(Crystals.CERES), HAUMEA(Crystals.HAUMEA), QUAOAR(Crystals.QUAOAR), ORCUS(Crystals.ORCUS), ERIS(Crystals.ERIS);

        private final Crystals item;

        Tags(Crystals crystal) {
            this.item = crystal;
        }

        @Override
        public TagKey<Item> get() {
            return TagKey.create(Registries.ITEM, id());
        }

        @Override
        public String path() {
            return "gems/" + name().toLowerCase() + "ite";
        }

        @Override
        public void registerItemTag(HolderLookup.@NotNull Provider provider, TagAppender<Item> tag) {
            tag.add(item.get().getKey());
        }
    }
}
