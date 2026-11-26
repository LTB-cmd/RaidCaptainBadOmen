package dev.ltb.raidcaptainbadomen;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.monster.Pillager;
import net.minecraft.world.entity.raid.Raid;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Items;

public final class RaidCaptainBadOmenMod implements ModInitializer {
    private static final int BAD_OMEN_DURATION_TICKS = 6_000;

    @Override
    public void onInitialize() {
        ServerLivingEntityEvents.AFTER_DEATH.register((entity, damageSource) -> {
            if (!(entity instanceof Pillager pillager)) {
                return;
            }

            // A raid captain wears its ominous banner in the head equipment slot.
            if (!pillager.getItemBySlot(EquipmentSlot.HEAD).is(Items.WHITE_BANNER)) {
                return;
            }

            if (!(entity.level() instanceof ServerLevel serverLevel)) {
                return;
            }

            // Only trigger for a captain that died inside an ongoing raid.
            Raid raid = serverLevel.getRaids().getRaidAt(entity.blockPosition());
            if (raid == null) {
                return;
            }

            if (damageSource.getEntity() instanceof ServerPlayer player) {
                player.addEffect(new MobEffectInstance(MobEffects.BAD_OMEN, BAD_OMEN_DURATION_TICKS, 0));
            }
        });
    }
}
