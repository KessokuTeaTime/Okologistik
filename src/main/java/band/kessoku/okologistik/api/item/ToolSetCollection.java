package band.kessoku.okologistik.api.item;

import band.kessoku.okologistik.utils.NameUtils;
import band.kessoku.okologistik.utils.RecipeUtils;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.triggers.CriteriaTriggers;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.renderer.item.ClientItem;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public final class ToolSetCollection {
    private DeferredItem<Item> sword;
    private DeferredItem<Item> axe;
    private DeferredItem<Item> pickaxe;
    private DeferredItem<Item> shovel;
    private DeferredItem<Item> hoe;
    private DeferredItem<Item> spear;

    private final String name;
    private final ToolMaterial material;

    public ToolSetCollection(String name, ToolMaterial material) {
        this.name = name;
        this.material = material;
    }

    public void register(DeferredRegister.Items register) {
        this.sword = register.registerItem(this.name + "_sword", this::createSword);
        this.axe = register.registerItem(this.name + "_axe", this::createAxe);
        this.pickaxe = register.registerItem(this.name + "_pickaxe", this::createPickaxe);
        this.shovel = register.registerItem(this.name + "_shovel", this::createShovel);
        this.hoe = register.registerItem(this.name + "_hoe", this::createHoe);
        this.spear = register.registerItem(this.name + "_spear", this::createSpear);
    }

    public void registerModels(ItemModelGenerators generators) {
        for (DeferredItem<Item> tool : List.of(sword, axe, pickaxe, shovel, hoe)) {
            generators.declareCustomModelItem(tool.get());
        }
        generators.itemModelOutput.accept(spear.get(),
                ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(spear.get())),
                new ClientItem.Properties(true, false, 1.95F));
    }

    public void registerLocalizations(LanguageProvider provider) {
        provider.add(this.sword().get(), NameUtils.regNameToLocalizedName(this.name, "sword"));
        provider.add(this.axe().get(), NameUtils.regNameToLocalizedName(this.name, "axe"));
        provider.add(this.pickaxe().get(), NameUtils.regNameToLocalizedName(this.name, "pickaxe"));
        provider.add(this.shovel().get(), NameUtils.regNameToLocalizedName(this.name, "shovel"));
        provider.add(this.hoe().get(), NameUtils.regNameToLocalizedName(this.name, "hoe"));
        provider.add(spear.get(), NameUtils.regNameToLocalizedName(this.name, "spear"));
    }

    public void acceptToolTab(CreativeModeTab.Output output) {
        output.accept(this.axe().get());
        output.accept(this.pickaxe().get());
        output.accept(this.shovel().get());
        output.accept(this.hoe().get());
    }

    public void registerRecipes(HolderLookup.Provider provider, RecipeOutput output) {
        final HolderLookup.RegistryLookup<Item> lookup = provider.lookupOrThrow(Registries.ITEM);
        createRecipe(lookup, RecipeCategory.COMBAT, this.sword().get())
                .pattern("X")
                .pattern("X")
                .pattern("#")
                .save(output);

        createRecipe(lookup, RecipeCategory.TOOLS, this.axe().get())
                .pattern("XX")
                .pattern("X#")
                .pattern(" #")
                .save(output);

        createRecipe(lookup, RecipeCategory.TOOLS, this.axe().get())
                .pattern("XX")
                .pattern("#X")
                .pattern("# ")
                .save(output);

        createRecipe(lookup, RecipeCategory.TOOLS, this.pickaxe().get())
                .pattern("XXX")
                .pattern(" # ")
                .pattern(" # ")
                .save(output);

        createRecipe(lookup, RecipeCategory.TOOLS, this.shovel().get())
                .pattern("X")
                .pattern("#")
                .pattern("#")
                .save(output);

        createRecipe(lookup, RecipeCategory.TOOLS, this.hoe().get())
                .pattern("XX")
                .pattern(" #")
                .pattern(" #")
                .save(output);

        createRecipe(lookup, RecipeCategory.TOOLS, this.hoe().get())
                .pattern("XX")
                .pattern("# ")
                .pattern("# ")
                .save(output);
    }
    
    private ShapedRecipeBuilder createRecipe(HolderLookup.RegistryLookup<Item> lookup, RecipeCategory category, ItemLike item) {
        return ShapedRecipeBuilder.shaped(lookup, category, item)
                .define('X', this.material.repairItems())
                .define('#', Items.STICK)
                .unlockedBy("has_" + this.material.repairItems().location().getPath(), RecipeUtils.has(lookup, this.material.repairItems()));
    }

    public void acceptWeaponTab(CreativeModeTab.Output output) {
        output.accept(this.sword().get());
        output.accept(spear.get());
    }

    private Item createSpear(Item.Properties properties) {
        // Vanilla iron spear timing and velocity thresholds, with this set's material.
        return new Item(properties.spear(material, 0.95F, 0.95F, 0.6F, 2.5F, 11.0F, 6.75F, 5.1F, 11.25F, 4.6F));
    }

    private Item createSword(Item.Properties properties) {
        return new Item(properties.sword(this.material, 3.0f, -2.4f));
    }

    private Item createAxe(Item.Properties properties) {
        return new AxeItem(this.material, 6.0f, -3.1f, properties);
    }

    private Item createPickaxe(Item.Properties properties) {
        return new Item(properties.pickaxe(this.material, 1.0f, -2.8f));
    }

    private Item createShovel(Item.Properties properties) {
        return new ShovelItem(this.material, 1.5f, -3.0f, properties);
    }

    private Item createHoe(Item.Properties properties) {
        return new HoeItem(this.material, -2.0f, -1.0f, properties);
    }

    public DeferredItem<Item> sword() {
        return sword;
    }

    public DeferredItem<Item> axe() {
        return axe;
    }

    public DeferredItem<Item> pickaxe() {
        return pickaxe;
    }

    public DeferredItem<Item> shovel() {
        return shovel;
    }

    public DeferredItem<Item> hoe() {
        return hoe;
    }
}
