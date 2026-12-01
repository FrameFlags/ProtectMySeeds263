package itamio.protectmyseeds;

import net.minecraft.world.level.block.FarmBlock;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.level.BlockEvent;

@Mod(ProtectMySeedsNeoForgeMod.MOD_ID)
public class ProtectMySeedsNeoForgeMod {
    public static final String MOD_ID = "protectmyseeds263";

    public ProtectMySeedsNeoForgeMod(IEventBus eventBus) {
        NeoForge.EVENT_BUS.addListener(this::onFarmlandTrample);
    }

    private void onFarmlandTrample(BlockEvent.FarmlandTrampleEvent event) {
        event.setCanceled(true);
    }
}
