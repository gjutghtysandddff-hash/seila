package br.edu.parasita.item;
import net.minecraft.network.chat.Component;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class InfectionSporeItem extends Item {
    public InfectionSporeItem(Properties properties) { super(properties); }
    @Override public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            CompoundTag data = player.getPersistentData();
            int old = data.getInt("parasita_stage");
            int stage = Math.min(3, old + 1);
            data.putInt("parasita_stage", stage);
            player.displayClientMessage(Component.literal(stage == old ?
                "A infeccao ja esta no estagio maximo." : "A infeccao avancou para o estagio " + stage + "."), true);
            if (!player.getAbilities().instabuild) stack.shrink(1);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
