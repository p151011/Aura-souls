package com.aurasouls.registry;

import com.aurasouls.AuraSouls;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEffects {
    public static final DeferredRegister<MobEffect> EFFECTS = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, AuraSouls.MODID);
    private static RegistryObject<MobEffect> aura(String name, int color) {
        return EFFECTS.register(name, () -> new MobEffect(MobEffectCategory.BENEFICIAL, color) {});
    }
    public static final RegistryObject<MobEffect> GOLDEN = aura("golden_aura", 0xFFD700);
    public static final RegistryObject<MobEffect> SHADOW = aura("shadow_aura", 0x5511AA);
    public static final RegistryObject<MobEffect> FROST = aura("frost_aura", 0x66D9FF);
    public static final RegistryObject<MobEffect> INFERNO = aura("inferno_aura", 0xFF3B16);
    public static final RegistryObject<MobEffect> NATURE = aura("nature_aura", 0x35D05A);
    public static final RegistryObject<MobEffect> COSMIC = aura("cosmic_aura", 0xB45CFF);
    public static final RegistryObject<MobEffect> GOD = aura("god_aura", 0xFFF2B0);
}
