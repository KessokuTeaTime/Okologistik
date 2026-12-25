package band.kessoku.okologistik.common.items.misc;

import band.kessoku.okologistik.Okologistik;
import band.kessoku.okologistik.api.item.ModItem;
import band.kessoku.okologistik.api.ref.RefTag;
import band.kessoku.okologistik.common.items.MiscItems;
import net.minecraft.advancements.triggers.CriteriaTriggers;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.network.chat.Component;
import net.minecraft.references.ItemIds;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SpawnerBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.neoforged.neoforge.common.data.LanguageProvider;
import org.jetbrains.annotations.NotNull;

import java.util.List;

import static band.kessoku.okologistik.utils.RecipeUtils.has;

public class RecordKeyItem extends ModItem {
    public RecordKeyItem() {
        super("record_key", new Item.Properties()
                .stacksTo(1)
                .fireResistant()
                .rarity(Rarity.UNCOMMON)
                .durability(10)
                .component(DataComponents.LORE, new ItemLore(List.of(
                        Component.translatable("item.okologistik.record_key.tooltip")
                )))
        );
    }

    @Override
    public @NotNull InteractionResult useOn(@NotNull UseOnContext context) {
        final Level level = context.getLevel();
        final BlockPos pos = context.getClickedPos();
        final Player player = context.getPlayer();
        final BlockState state = level.getBlockState(pos);
        if (state.getBlock() instanceof SpawnerBlock) {
            ItemStack itemInHand = context.getItemInHand();
            if (player instanceof ServerPlayer serverPlayer) {
                CriteriaTriggers.ITEM_USED_ON_BLOCK.trigger(serverPlayer, pos, itemInHand);
            }

            level.playSound(player, pos, SoundEvents.SPAWNER_BREAK, SoundSource.BLOCKS, 1.0F, 1.0F);
            level.addParticle(() -> ParticleTypes.FLAME, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 0.0, 0.0, 0.0);
            level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
            level.gameEvent(GameEvent.BLOCK_DESTROY, pos, GameEvent.Context.of(player, Blocks.AIR.defaultBlockState()));

            if (player != null) {
                itemInHand.hurtAndBreak(1, player, context.getHand().asEquipmentSlot());
                player.addItem(new ItemStack(Blocks.SPAWNER));
            }

            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    @Override
    public void addLocalization(LanguageProvider languageProvider) {
        languageProvider.addItem(MiscItems.RECORD_KEY.get(), "Record Key");
        languageProvider.add("item.okologistik.record_key.tooltip", "Right click to record a spawner");
    }

    @Override
    public void addModel(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(MiscItems.RECORD_KEY.asItem(), ModelTemplates.FLAT_HANDHELD_ITEM);
    }

    @Override
    public void addRecipe(HolderLookup.Provider provider, RecipeOutput output) {
        final var items = provider.lookupOrThrow(Registries.ITEM);
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, MiscItems.RECORD_KEY)
                .pattern("A")
                .pattern("B")
                .pattern("B")
                .define('A', Items.ECHO_SHARD)
                .define('B', Items.COPPER_NUGGET)
                .unlockedBy("has_echo_shard", has(items, Items.ECHO_SHARD))
                .save(output);
    }

    public enum RecordItemTag implements RefTag<Item> {
        RECORD_ITEMS;

        @Override
        public TagKey<Item> get() {
            return TagKey.create(Registries.ITEM, id());
        }

        @Override
        public String namespace() {
            return Okologistik.MOD_ID;
        }

        @Override
        public String path() {
            return "record_items";
        }

        @Override
        public void registerItemTag(HolderLookup.@NotNull Provider provider, TagAppender<Item> tag) {
            tag.add(ItemIds.SLIME_BALL).add(ItemIds.HONEYCOMB).add(ItemIds.MAGMA_CREAM);
        }
    }
}
