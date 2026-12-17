package br.edu.parasita.registry;
import br.edu.parasita.ParasitaMod;
import br.edu.parasita.item.*;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, ParasitaMod.MOD_ID);
    public static final RegistryObject<Item> PARASITE_SPORE = ITEMS.register("parasite_spore", () -> new InfectionSporeItem(new Item.Properties().stacksTo(16)));
    public static final RegistryObject<Item> PARASITE_CORE = ITEMS.register("parasite_core", () -> new ParasiteCoreItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> SYMBIOTE_CLAW = ITEMS.register("symbiote_claw", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> LIVING_TENDRIL = ITEMS.register("living_tendril", () -> new Item(new Item.Properties().stacksTo(16)));
    public static final RegistryObject<Item> INFECTED_HEART = ITEMS.register("infected_heart", () -> new InfectionSporeItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> FIELD_JOURNAL = ITEMS.register("field_journal", () -> new FieldJournalItem(new Item.Properties().stacksTo(1)));
}
