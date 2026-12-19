package band.kessoku.okologistik.api.ref;

import band.kessoku.okologistik.utils.NameUtils;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

public interface Ref<R, T extends R> {
    /**
     * Share with Enum's name() method.
     * @return the name of the reference.
     */
    String name();

    /**
     * @return the deferred holder of the reference.
     */
    DeferredHolder<R, T> get();

    /**
     * Register all references
     * @param deferredRegister the deferred register
     */
    void register(DeferredRegister<R> deferredRegister);

    // LOCALIZATION
    default @NotNull String getLocalizedName() {
        return NameUtils.refNameToLocalizedName(name());
    }

    default void addLocalization(LanguageProvider languageProvider) {
        throw new UnsupportedOperationException("Not implemented in this reference");
    }

    // MODEL & CLIENT ITEM & BLOCK STATE
    default void addModel(ModelProvider provider, BlockModelGenerators blockModelGenerators, ItemModelGenerators itemModelGenerators) {
        throw new UnsupportedOperationException("Not implemented in this reference");
    }

    // RECIPES
    default void addRecipe(HolderLookup.Provider provider, RecipeOutput output) {
        throw new UnsupportedOperationException("Not implemented in this reference");
    }
}
