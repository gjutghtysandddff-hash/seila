package br.edu.parasita;
import br.edu.parasita.registry.ModCreativeTabs;
import br.edu.parasita.registry.ModItems;
import br.edu.parasita.system.InfectionEvents;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(ParasitaMod.MOD_ID)
public class ParasitaMod {
    public static final String MOD_ID = "parasita";
    public ParasitaMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(bus);
        ModCreativeTabs.TABS.register(bus);
        MinecraftForge.EVENT_BUS.register(InfectionEvents.class);
    }
}
