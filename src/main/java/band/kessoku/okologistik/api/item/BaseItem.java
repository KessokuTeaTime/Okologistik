package band.kessoku.okologistik.api.item;

import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

public interface BaseItem {

    @NotNull String getLocalizedName();

    default void addLocalization(LanguageProvider languageProvider) {}

    default void addModel(ItemModelGenerators itemModelGenerators) {}

    default void addRecipe(HolderLookup.Provider provider, RecipeOutput output) {}

}
