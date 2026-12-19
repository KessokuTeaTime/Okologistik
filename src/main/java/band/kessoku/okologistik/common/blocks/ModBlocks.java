package band.kessoku.okologistik.common.blocks;

import band.kessoku.okologistik.api.ref.Ref;
import band.kessoku.okologistik.utils.RegistryUtils;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    private static final DeferredRegister<Block> BLOCKS = RegistryUtils.create(DeferredRegister::createBlocks);

    public static void register(IEventBus eventBus) {
        registerRefs(CrystalBlocks.values());
        BLOCKS.register(eventBus);
    }

    private static <T extends Block> void registerRefs(Ref<Block, T>[] refs) {
        for (Ref<Block, T> ref : refs) {
            ref.register(BLOCKS);
        }
    }

}
