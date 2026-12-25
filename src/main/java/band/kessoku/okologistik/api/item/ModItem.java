package band.kessoku.okologistik.api.item;

import band.kessoku.okologistik.utils.NameUtils;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;

public class ModItem extends Item implements BaseItem {
    protected final String name;

    public ModItem(String name) {
        this(name, new Item.Properties());
    }

    public ModItem(String name, Properties properties) {
        super(properties);
        this.name = name;
    }

    public @NotNull String name() {
        return name;
    }

    @Override
    public @NotNull String getLocalizedName() {
        return NameUtils.regNameToLocalizedName(name);
    }

    @Override
    public void addModel(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(this, ModelTemplates.FLAT_ITEM);
    }
}
