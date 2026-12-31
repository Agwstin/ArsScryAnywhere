package io.github.agwstin.arsscryanywhere.mixin;

import com.hollingsworth.arsnouveau.api.spell.SpellContext;
import com.hollingsworth.arsnouveau.common.spell.method.MethodTouch;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/// Touch resolves in the caster's level instead of the level the spell was cast in.
/// Through a Scry Crystal in another dimension that hits the crystal's coordinates in the caster's
/// own dimension, so use the spell context's level. They are the same level for a regular cast.
@Mixin(MethodTouch.class)
public abstract class MethodTouchMixin {
    @ModifyExpressionValue(
            method = {
                    "onCastOnBlock(Lnet/minecraft/world/phys/BlockHitResult;Lnet/minecraft/world/entity/LivingEntity;Lcom/hollingsworth/arsnouveau/api/spell/SpellStats;Lcom/hollingsworth/arsnouveau/api/spell/SpellContext;Lcom/hollingsworth/arsnouveau/api/spell/SpellResolver;)Lcom/hollingsworth/arsnouveau/api/spell/CastResolveType;",
                    "onCastOnEntity(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/InteractionHand;Lcom/hollingsworth/arsnouveau/api/spell/SpellStats;Lcom/hollingsworth/arsnouveau/api/spell/SpellContext;Lcom/hollingsworth/arsnouveau/api/spell/SpellResolver;)Lcom/hollingsworth/arsnouveau/api/spell/CastResolveType;"
            },
            at = {
                    @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;getCommandSenderWorld()Lnet/minecraft/world/level/Level;"),
                    @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;level()Lnet/minecraft/world/level/Level;"),
                    @At(value = "FIELD", target = "Lnet/minecraft/world/entity/LivingEntity;level:Lnet/minecraft/world/level/Level;")
            }
    )
    private Level arsscryanywhere$useSpellLevel(Level casterLevel, @Local(argsOnly = true) SpellContext spellContext) {
        return spellContext.level != null ? spellContext.level : casterLevel;
    }
}
