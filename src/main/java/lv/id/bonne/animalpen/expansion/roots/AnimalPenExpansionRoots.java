package lv.id.bonne.animalpen.expansion.roots;


import lv.id.bonne.animalpen.expansion.roots.functions.SproutGiftFunction;
import lv.id.bonne.animalpen.expansion.roots.provider.AnimalPenExpansionRootsDataGen;
import lv.id.bonne.animalpen.processing.function.wrapper.EntityFunctionEntry;
import lv.id.bonne.animalpen.registries.AnimalPenFunctionRegistry;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;


// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(AnimalPenExpansionRoots.MOD_ID)
public class AnimalPenExpansionRoots
{
    public AnimalPenExpansionRoots(IEventBus modEventBus)
    {
        ENTITY_FUNCTIONS.register(modEventBus);
        modEventBus.addListener(AnimalPenExpansionRootsDataGen::gatherData);
    }


    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "animal_pen_expansion_roots";


    public static final DeferredRegister<EntityFunctionEntry> ENTITY_FUNCTIONS =
        DeferredRegister.create(AnimalPenFunctionRegistry.ENTITY_FUNCTIONS_REGISTRY_KEY, MOD_ID);


    public static final DeferredHolder<EntityFunctionEntry, EntityFunctionEntry> SPROUT_GIFT =
        ENTITY_FUNCTIONS.register("sprout_gift", () -> new EntityFunctionEntry(new SproutGiftFunction()));
}
