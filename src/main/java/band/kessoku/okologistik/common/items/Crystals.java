package band.kessoku.okologistik.common.items;

import band.kessoku.okologistik.api.ref.Ref;
import band.kessoku.okologistik.api.ref.RefTag;
import band.kessoku.okologistik.utils.NameUtils;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

public enum Crystals implements Ref<Item, Item> {
    CERES, HAUMEA, QUAOAR, ORCUS, ERIS;

    private DeferredItem<Item> deferredItem;

    public int tier() {
        return ordinal() + 1;
    }

    @Override
    public DeferredHolder<Item, Item> get() {
        return deferredItem;
    }

    @Override
    public void register(DeferredRegister<Item> deferredRegister) {
        this.deferredItem = ((DeferredRegister.Items) deferredRegister).registerSimpleItem(this.name().toLowerCase() + "ite_crystal");
    }

    @Override
    public @NotNull String getLocalizedName() {
        return NameUtils.refNameToLocalizedName(name() + "ITE_CRYSTAL");
    }

    @Override
    public void addLocalization(LanguageProvider languageProvider) {
        languageProvider.addItem(get(), getLocalizedName());
    }

    @Override
    public void addModel(ModelProvider provider, BlockModelGenerators blockModelGenerators, ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(get().get(), ModelTemplates.FLAT_ITEM);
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
        public void registerItemTag(TagAppender<Item> tag) {
            tag.add(item.get().getKey());
        }
    }
}
