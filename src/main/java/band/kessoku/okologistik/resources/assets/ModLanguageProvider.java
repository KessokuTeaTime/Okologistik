package band.kessoku.okologistik.resources.assets;

import band.kessoku.okologistik.Okologistik;
import band.kessoku.okologistik.api.ref.Ref;
import band.kessoku.okologistik.common.items.Crystals;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.data.LanguageProvider;

public final class ModLanguageProvider extends LanguageProvider {
    public ModLanguageProvider(PackOutput output) {
        super(output, Okologistik.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        registerItemTranslations(Crystals.values());
    }

    public <T extends Item> void registerItemTranslations(Ref<Item, T>[] refs) {
        try {
            for (Ref<Item, T> ref : refs) {
                ref.addLocalization(this);
            }
        } catch (UnsupportedOperationException e) {
            Okologistik.LOGGER.warn("Failed to add localization for some items: {}", e.getMessage());
        }
    }
}
