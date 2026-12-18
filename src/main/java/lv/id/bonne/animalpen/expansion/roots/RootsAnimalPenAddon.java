//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.expansion.roots;


import lv.id.bonne.animalpen.api.AnimalPenAddon;
import lv.id.bonne.animalpen.api.AnimalPenClientRegistrar;
import lv.id.bonne.animalpen.api.AnimalPenPlugin;
import mysticmods.roots.init.ModEntities;


/**
 * Animal Pen addon entry point. Animal Pen finds it by the {@link AnimalPenPlugin} annotation.
 */
@AnimalPenPlugin
public class RootsAnimalPenAddon implements AnimalPenAddon
{
    @Override
    public void registerClient(AnimalPenClientRegistrar registrar)
    {
        // The aviary marks mobs as airborne, and the owl model then shows its flying pose.
        // Put the owl back on the ground, so it stands on the aviary floor.
        // Animal Pen 2.6.0 runs this only once per tick, so AviaryOwlPoseFix also does it on every frame.
        registrar.registerAviaryAnimation(ModEntities.OWL.get(), mob -> mob.setOnGround(true), FLOOR_OFFSET);
    }


    /**
     * Moves a mob from the aviary centre down to its floor.
     */
    private static final float FLOOR_OFFSET = -4 / 16f;
}
