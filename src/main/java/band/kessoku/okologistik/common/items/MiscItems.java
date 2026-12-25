package band.kessoku.okologistik.common.items;

import band.kessoku.okologistik.api.item.ModItem;
import band.kessoku.okologistik.api.item.ModItemRef;
import band.kessoku.okologistik.common.items.misc.RecordKeyItem;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

public enum MiscItems implements ModItemRef {
    RECORD_KEY(RecordKeyItem::new);

    private final Supplier<ModItem> itemSupplier;

    private DeferredItem<ModItem> item;

    MiscItems(Supplier<ModItem> itemSupplier) {
        this.itemSupplier = itemSupplier;
    }

    @Override
    public DeferredHolder<Item, ModItem> get() {
        return this.item;
    }

    @Override
    public void register(DeferredRegister.Items items) {
        this.item = items.register(this.name().toLowerCase(), itemSupplier);
    }

    @Override
    public @NotNull String getLocalizedName() {
        return item.get().getLocalizedName();
    }

    @Override
    public void addLocalization(LanguageProvider languageProvider) {
        item.get().addLocalization(languageProvider);
    }

    @Override
    public void addModel(ModelProvider provider, BlockModelGenerators blockModelGenerators, ItemModelGenerators itemModelGenerators) {
        item.get().addModel(itemModelGenerators);
    }

    @Override
    public void addRecipe(HolderLookup.Provider provider, RecipeOutput output) {
        item.get().addRecipe(provider, output);
    }
}
