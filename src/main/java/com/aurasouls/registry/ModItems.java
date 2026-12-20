package com.aurasouls.registry;

import com.aurasouls.AuraSouls;
import net.minecraft.world.effect.MobEffect;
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

import java.util.List;
import java.util.function.Supplier;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, AuraSouls.MODID);

    private static RegistryObject<Item> aura(String id, Supplier<MobEffect> effect) {
        return ITEMS.register(id, () -> new AuraItem(effect));
    }

    public static final RegistryObject<Item> GOLDEN_AURA = aura("golden_aura_core", ModEffects.GOLDEN::get);
    public static final RegistryObject<Item> SHADOW_AURA = aura("shadow_aura_core", ModEffects.SHADOW::get);
    public static final RegistryObject<Item> FROST_AURA = aura("frost_aura_core", ModEffects.FROST::get);
    public static final RegistryObject<Item> INFERNO_AURA = aura("inferno_aura_core", ModEffects.INFERNO::get);
    public static final RegistryObject<Item> NATURE_AURA = aura("nature_aura_core", ModEffects.NATURE::get);
    public static final RegistryObject<Item> COSMIC_AURA = aura("cosmic_aura_core", ModEffects.COSMIC::get);
    public static final RegistryObject<Item> GOD_AURA = aura("god_aura_core", ModEffects.GOD::get);

    public static final List<Supplier<MobEffect>> ALL_AURAS = List.of(
        ModEffects.GOLDEN::get, ModEffects.SHADOW::get, ModEffects.FROST::get,
        ModEffects.INFERNO::get, ModEffects.NATURE::get, ModEffects.COSMIC::get,
        ModEffects.GOD::get
    );

    private static class AuraItem extends Item {
        private final Supplier<MobEffect> effect;

        AuraItem(Supplier<MobEffect> effect) {
            super(new Item.Properties().stacksTo(1));
            this.effect = effect;
        }

        @Override
        public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
            if (!level.isClientSide) {
                MobEffect selected = effect.get();
                // Right-clicking the currently active core toggles that aura off.
                if (player.hasEffect(selected)) {
                    player.removeEffect(selected);
                } else {
                    // Only one aura can be active at a time.
                    for (Supplier<MobEffect> aura : ALL_AURAS) {
                        player.removeEffect(aura.get());
                    }
                    player.addEffect(new MobEffectInstance(selected, 20 * 60 * 60, 0, false, false, true));
                }
            }
            return InteractionResultHolder.sidedSuccess(player.getItemInHand(hand), level.isClientSide);
        }
    }
}
