package br.edu.parasita.system;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class InfectionEvents {
    private InfectionEvents() {}

    // O simbionte impede um golpe fatal uma vez por ciclo de recarga.
    @SubscribeEvent
    public static void onFatalDamage(LivingDamageEvent event) {
        if (!(event.getEntity() instanceof Player player) || player.level().isClientSide) return;
        CompoundTag data = player.getPersistentData();
        int stage = data.getInt("parasita_stage");
        if (stage < 1 || player.getHealth() - event.getAmount() > 0.0F) return;

        long now = player.level().getGameTime();
        long readyAt = data.getLong("parasita_takeover_ready");
        if (now < readyAt) return;

        event.setCanceled(true);
        player.setHealth(Math.max(6.0F, player.getMaxHealth() * 0.35F));
        player.clearFire();
        player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 20 * 8, 1));
        player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 20 * 12, Math.min(2, stage - 1)));
        player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 20 * 12, 1));
        data.putLong("parasita_takeover_ready", now + 20L * 60L * 10L);
        data.putInt("parasita_stage", Math.min(3, stage + 1));
        player.displayClientMessage(Component.literal("O PARASITA ASSUMIU O CONTROLE. Seu corpo foi protegido... por enquanto."), false);
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Player player = event.player;
        if (player.level().isClientSide || player.isSpectator()) return;
        CompoundTag data = player.getPersistentData();
        int stage = data.getInt("parasita_stage");
        if (stage <= 0) return;

        int resistance = data.getInt("parasita_resistance");
        if (player.isCrouching()) resistance = Math.min(100, resistance + 1);
        else resistance = Math.max(0, resistance - 1);
        data.putInt("parasita_resistance", resistance);

        long time = player.level().getDayTime() % 24000L;
        boolean night = time >= 13000L && time <= 23000L;
        if (night && stage >= 2 && resistance < 100 && player.tickCount % 100 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 80, stage - 1));
            player.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 80, 0));
            player.displayClientMessage(Component.literal("O parasita tenta controlar seus movimentos... Agache para resistir!"), true);
        } else if (night && stage >= 2 && resistance >= 100 && player.tickCount % 200 == 0) {
            player.displayClientMessage(Component.literal("Voce resistiu ao impulso do parasita."), true);
        }
    }
}
