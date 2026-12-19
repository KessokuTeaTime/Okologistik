package band.kessoku.okologistik.common.items.tool;

import band.kessoku.okologistik.api.ref.RefTag;
import band.kessoku.okologistik.common.items.Crystals;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;

public final class ModToolMaterial {

    public static final ToolMaterial CERESITE = create(150, 4.5f, 1.0f, 20, Crystals.Tags.CERES);
    public static final ToolMaterial HAUMEAITE = create(172, 4.8f, 1.2f, 20, Crystals.Tags.HAUMEA);
    public static final ToolMaterial QUAOARITE = create(188, 5.3f, 1.8f, 21, Crystals.Tags.QUAOAR);
    public static final ToolMaterial ORCUSITE = create(201, 5.8f, 1.9f, 22, Crystals.Tags.ORCUS);
    public static final ToolMaterial ERISITE = create(225, 6.0f, 2.0f, 24, Crystals.Tags.ERIS);

    private static ToolMaterial create(int durability, float miningSpeed, float attackDamage, int enchantability, RefTag<Item> repairItem) {
        return new ToolMaterial(
                BlockTags.INCORRECT_FOR_IRON_TOOL,
                durability, miningSpeed, attackDamage, enchantability,
                repairItem.get()
        );
    }

}
