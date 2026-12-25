package band.kessoku.okologistik.resources.assets;

import band.kessoku.okologistik.Okologistik;
import band.kessoku.okologistik.api.ref.Ref;
import band.kessoku.okologistik.common.blocks.CrystalBlocks;
import band.kessoku.okologistik.common.items.Crystals;
import band.kessoku.okologistik.common.items.MiscItems;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.data.LanguageProvider;

public final class ModLanguageProvider extends LanguageProvider {
    public ModLanguageProvider(PackOutput output) {
        super(output, Okologistik.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        add("itemGroup.okologistik", "Okologistik");

        registerRefTranslations(Crystals.values());
        registerRefTranslations(MiscItems.values());

        registerRefTranslations(CrystalBlocks.values());
    }

    public void registerRefTranslations(Ref<?, ?>[] refs) {
        for (Ref<?, ?> ref : refs) {
            ref.addLocalization(this);
        }
    }
}
