package lv.id.bonne.animalpen.expansion.roots.provider;


import org.jetbrains.annotations.NotNull;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import lv.id.bonne.animalpen.data.provider.AnimalInteractionProvider;
import lv.id.bonne.animalpen.expansion.roots.AnimalPenExpansionRoots;
import lv.id.bonne.animalpen.interaction.function.FunctionKey;
import lv.id.bonne.animalpen.interaction.ingredient.CustomIngredient;
import lv.id.bonne.animalpen.interaction.model.AnimalInteraction;
import mysticmods.roots.api.RootsTags;
import mysticmods.roots.init.ModEntities;
import mysticmods.roots.init.ModItems;
import mysticmods.roots.init.ModSounds;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.PackOutput;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Items;


/**
 * Animal Interaction Data Provider. Each interaction is written into its own
 * `animal_interactions/<entity>/<interaction>.json` file.
 */
public class ModAnimalInteractionProvider extends AnimalInteractionProvider
{
    public ModAnimalInteractionProvider(PackOutput generator,
        CompletableFuture<HolderLookup.Provider> lookupProvider)
    {
        super(generator, lookupProvider);
    }


    @Override
    @NotNull
    public CompletableFuture<?> generateData(CachedOutput cache)
    {
        return this.registries.thenCompose(provider ->
        {
            List<CompletableFuture<?>> futureList = new ArrayList<>();

            this.generateRoots((entityType, interactionName, interactions) ->
                futureList.add(this.generateInteractionsPerInteractionName(cache,
                    entityType,
                    interactionName,
                    interactions,
                    ROOTS)));

            return CompletableFuture.allOf(futureList.toArray(CompletableFuture[]::new));
        });
    }


    /**
     * Generates interactions for all Roots animals.
     */
    private void generateRoots(InteractionWriter writer)
    {
        EntityType<?> entity;

        // Duck and deer have no ambient sound in Roots.

        entity = ModEntities.DUCK.get();
        this.feeding(writer, entity, CustomIngredient.of(RootsTags.Items.DUCK_FOOD));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.of(Items.FEATHER));

        entity = ModEntities.BEETLE.get();
        this.feeding(writer, entity, CustomIngredient.of(RootsTags.Items.BEETLE_FOOD));
        this.attack(writer, entity, PEN_ATTACK_TOOLS,
            CustomIngredient.of(ModItems.CARAPACE.get(), Items.SLIME_BALL));

        entity = ModEntities.DEER.get();
        this.feeding(writer, entity, CustomIngredient.of(RootsTags.Items.DEER_FOOD));
        this.attack(writer, entity, PEN_ATTACK_TOOLS,
            CustomIngredient.of(ModItems.ANTLERS.get(), ModItems.VENISON.get(), Items.LEATHER));

        entity = ModEntities.FENNEC.get();
        this.feeding(writer, entity, CustomIngredient.of(RootsTags.Items.FENNEC_FOOD));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.of(ModItems.PELT.get()));
        this.ambient(writer, entity, ModSounds.FENNEC_IDLE.get());

        entity = ModEntities.JERBOA.get();
        this.feeding(writer, entity, CustomIngredient.of(RootsTags.Items.JERBOA_FOOD));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, CustomIngredient.EMPTY);

        // Sprouts give a gift after feeding.

        this.sprout(writer, ModEntities.TAN_SPROUT.get(),
            CustomIngredient.of(Items.WHEAT, Items.POTATO, Items.GLOW_BERRIES));
        this.sprout(writer, ModEntities.PURPLE_SPROUT.get(),
            CustomIngredient.of(ModItems.AUBERGINE.get()));
        this.sprout(writer, ModEntities.GREEN_SPROUT.get(),
            CustomIngredient.of(Items.MELON_SLICE, Items.COCOA_BEANS));
        this.sprout(writer, ModEntities.RED_SPROUT.get(),
            CustomIngredient.of(Items.APPLE, Items.BEETROOT, Items.RED_MUSHROOM));
        this.sprout(writer, ModEntities.SNOW_SPROUT.get(),
            CustomIngredient.of(Items.SWEET_BERRIES, Items.BROWN_MUSHROOM));
        this.sprout(writer, ModEntities.MELODY_SPROUT.get(),
            CustomIngredient.of(Items.CHORUS_FRUIT));

        // Flying

        entity = ModEntities.OWL.get();
        this.feeding(writer, entity, CustomIngredient.of(RootsTags.Items.OWL_FOOD));
        this.attack(writer, entity, AVIARY_ATTACK_TOOLS, CustomIngredient.of(Items.FEATHER));
    }


// ---------------------------------------------------------------------
// Section: Helpers
// ---------------------------------------------------------------------


    private void sprout(InteractionWriter writer, EntityType<?> entity, CustomIngredient drops)
    {
        writer.write(entity, "feeding", this.generateFood(CustomIngredient.of(RootsTags.Items.SPROUT_FOOD),
            FunctionKey.of(AnimalPenExpansionRoots.SPROUT_GIFT.get())));
        this.attack(writer, entity, PEN_ATTACK_TOOLS, drops);
        this.ambient(writer, entity, ModSounds.SPROUT_AMBIENT.get());
    }


    private void feeding(InteractionWriter writer, EntityType<?> entity, CustomIngredient food)
    {
        writer.write(entity, "feeding", this.generateFood(food));
    }


    private void attack(InteractionWriter writer, EntityType<?> entity, CustomIngredient tools, CustomIngredient drops)
    {
        writer.write(entity, "attack", List.of(this.generateAttackTextDisplays(tools, drops)));
    }


    private void ambient(InteractionWriter writer, EntityType<?> entity, SoundEvent sound)
    {
        writer.write(entity, "ambient", List.of(this.generateAmbientSound(sound)));
    }


    /**
     * Writes interactions into `<entity>/<interactionName>.json`.
     */
    @FunctionalInterface
    private interface InteractionWriter
    {
        void write(EntityType<?> entity, String interactionName, List<AnimalInteraction> interactions);
    }


    private static final String ROOTS = "roots";
}
