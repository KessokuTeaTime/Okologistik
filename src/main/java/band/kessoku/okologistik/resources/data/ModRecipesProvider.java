package band.kessoku.okologistik.resources.data;

import band.kessoku.okologistik.api.ref.Ref;
import band.kessoku.okologistik.common.blocks.CrystalBlocks;
import band.kessoku.okologistik.common.items.Crystals;
import band.kessoku.okologistik.common.items.MiscItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public final class ModRecipesProvider extends RecipeProvider {
    public ModRecipesProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    @Override
    protected void buildRecipes() {
        for (Crystals value : Crystals.values()) {
            registerRecipes(value.toolSetCollection()::registerRecipes);
        }
        registerRefRecipes(MiscItems.values());
        registerRefRecipes(CrystalBlocks.values());
    }

    private void registerRefRecipes(Ref<?, ?>[] values) {
        for (Ref<?, ?> value : values) {
            registerRecipes(value::addRecipe);
        }
    }

    private void registerRecipes(BiConsumer<HolderLookup.Provider, RecipeOutput> registerConsumer) {
        registerConsumer.accept(this.registries, this.output);
    }

    public static class Runner extends RecipeProvider.Runner {
        public Runner(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
            super(output, lookupProvider);
        }

        @Override
        protected @NotNull RecipeProvider createRecipeProvider(@NotNull HolderLookup.Provider provider, @NotNull RecipeOutput output) {
            return new ModRecipesProvider(provider, output);
        }

        @Override
        public @NotNull String getName() {
            return "Okologistik Recipes";
        }
    }
}
