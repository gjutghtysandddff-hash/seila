package br.edu.parasita.registry;
import br.edu.parasita.ParasitaMod;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(net.minecraft.core.registries.Registries.CREATIVE_MODE_TAB, ParasitaMod.MOD_ID);
    public static final RegistryObject<CreativeModeTab> PARASITA_TAB = TABS.register("parasita", () ->
        CreativeModeTab.builder().title(Component.translatable("itemGroup.parasita"))
        .icon(() -> new ItemStack(ModItems.PARASITE_SPORE.get()))
        .displayItems((params, output) -> {
            output.accept(ModItems.PARASITE_SPORE.get()); output.accept(ModItems.PARASITE_CORE.get());
            output.accept(ModItems.SYMBIOTE_CLAW.get()); output.accept(ModItems.LIVING_TENDRIL.get());
            output.accept(ModItems.INFECTED_HEART.get()); output.accept(ModItems.FIELD_JOURNAL.get());
        }).build());
}
