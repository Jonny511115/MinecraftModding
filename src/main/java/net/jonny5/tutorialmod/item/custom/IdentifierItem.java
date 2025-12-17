package net.jonny5.tutorialmod.item.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;


public class IdentifierItem extends Item {

    public IdentifierItem(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public InteractionResult useOn(UseOnContext pContext) {
        Level level = pContext.getLevel();
        Player player = pContext.getPlayer();
        Block clickedBlock = level.getBlockState(pContext.getClickedPos()).getBlock();
        ResourceLocation id = ForgeRegistries.BLOCKS.getKey(clickedBlock);

        float hardness = clickedBlock.defaultDestroyTime();
        float resistance = clickedBlock.getExplosionResistance();
        int light = level.getLightEmission(pContext.getClickedPos());
        boolean isSolid = level.getBlockState(pContext.getClickedPos()).isSolid();

        if(!player.isShiftKeyDown()) {
            player.displayClientMessage(
                    Component.literal("Hold Shift to use.")
                            .withStyle(ChatFormatting.YELLOW),
                    true
            );
        }

        if(!level.isClientSide() && player instanceof ServerPlayer serverPlayer && player.isShiftKeyDown()) {
            player.sendSystemMessage(
                    Component.literal("Block type: ")
                            .append(clickedBlock.getName())
                            .append(Component.literal(" ("))
                            .append(Component.literal(id.toString()))
                            .append(Component.literal(")"))
            );
            player.sendSystemMessage(
                    Component.literal("Hardness: ")
                            .append(Component.literal(String.valueOf(hardness)))
            );
            player.sendSystemMessage(
                    Component.literal("Blast Resistance: ")
                            .append(Component.literal(String.valueOf(resistance)))
            );
            player.sendSystemMessage(
                    Component.literal("Light Level: ")
                            .append(Component.literal(String.valueOf(light)))
            );
            player.sendSystemMessage(
                    Component.literal("Solid: ")
                            .append(
                                    Component.literal(String.valueOf(isSolid))
                                            .withStyle(isSolid ? ChatFormatting.GREEN : ChatFormatting.RED)
                            )
            );
            pContext.getItemInHand().hurtAndBreak(
                    1,
                    (ServerLevel) level,
                    serverPlayer,
                item -> serverPlayer.onEquippedItemBroken(item, EquipmentSlot.MAINHAND)
            );

            level.playSound(null,
                    pContext.getClickedPos(),
                    SoundEvents.CHICKEN_DEATH,
                    SoundSource.BLOCKS
            );
        }
        return InteractionResult.SUCCESS;

    }
}
