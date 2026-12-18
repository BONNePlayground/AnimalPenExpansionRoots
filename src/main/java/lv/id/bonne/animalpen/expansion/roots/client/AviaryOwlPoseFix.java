//
// Created by BONNe
// Copyright - 2026
//


package lv.id.bonne.animalpen.expansion.roots.client;


import lv.id.bonne.animalpen.expansion.roots.AnimalPenExpansionRoots;
import mysticmods.roots.entity.OwlEntity;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLivingEvent;


/**
 * Keeps owls shown in an aviary in their standing pose.
 * <p>
 * Animal Pen 2.6.0 marks aviary mobs as airborne on every frame, but runs the addon animator
 * (which puts the owl on the ground) only once per tick. Between those frames the owl model
 * shows its flying pose. This sets the owl on the ground right before it is rendered.
 */
@EventBusSubscriber(modid = AnimalPenExpansionRoots.MOD_ID, value = Dist.CLIENT)
public final class AviaryOwlPoseFix
{
    private AviaryOwlPoseFix()
    {
    }


    @SubscribeEvent
    public static void onRenderLiving(RenderLivingEvent.Pre<?, ?> event)
    {
        // Aviary owls are display copies that are not added to the level. Owls in the world keep their pose.
        if (event.getEntity() instanceof OwlEntity owl && owl.level().getEntity(owl.getId()) != owl)
        {
            owl.setOnGround(true);
        }
    }
}
