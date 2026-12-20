package com.aurasouls.registry;

import com.aurasouls.AuraSouls;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, AuraSouls.MODID);
    private static RegistryObject<Item> aura(String id, java.util.function.Supplier<net.minecraft.world.effect.MobEffect> effect) {
        return ITEMS.register(id, () -> new AuraItem(effect));
    }
    public static final RegistryObject<Item> GOLDEN_AURA = aura("golden_aura_core", ModEffects.GOLDEN::get);
    public static final RegistryObject<Item> SHADOW_AURA = aura("shadow_aura_core", ModEffects.SHADOW::get);
    public static final RegistryObject<Item> FROST_AURA = aura("frost_aura_core", ModEffects.FROST::get);
    public static final RegistryObject<Item> INFERNO_AURA = aura("inferno_aura_core", ModEffects.INFERNO::get);
    public static final RegistryObject<Item> NATURE_AURA = aura("nature_aura_core", ModEffects.NATURE::get);
    public static final RegistryObject<Item> COSMIC_AURA = aura("cosmic_aura_core", ModEffects.COSMIC::get);

    private static class AuraItem extends Item {
        private final java.util.function.Supplier<net.minecraft.world.effect.MobEffect> effect;
        AuraItem(java.util.function.Supplier<net.minecraft.world.effect.MobEffect> effect) {
            super(new Item.Properties().stacksTo(1)); this.effect = effect;
        }
        @Override public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
            if (!level.isClientSide) {
                for (var aura : java.util.List.of(ModEffects.GOLDEN.get(), ModEffects.SHADOW.get(), ModEffects.FROST.get(), ModEffects.INFERNO.get(), ModEffects.NATURE.get(), ModEffects.COSMIC.get())) player.removeEffect(aura);
                player.addEffect(new MobEffectInstance(effect.get(), 20 * 60 * 60, 0, false, false, true));
            }
            return InteractionResultHolder.sidedSuccess(player.getItemInHand(hand), level.isClientSide);
        }
    }
}
