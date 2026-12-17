package br.edu.parasita.item;
import net.minecraft.network.chat.Component;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;

public class ParasiteCoreItem extends Item {
    public ParasiteCoreItem(Properties properties) { super(properties); }
    @Override public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            if (player.getPersistentData().getInt("parasita_stage") == 0) {
                player.displayClientMessage(Component.literal("O nucleo esta inerte. Voce precisa estar infectado."), true);
            } else {
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 300, 0));
                player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 300, 0));
                player.displayClientMessage(Component.literal("O simbionte responde ao nucleo."), true);
                if (!player.getAbilities().instabuild) stack.shrink(1);
            }
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
