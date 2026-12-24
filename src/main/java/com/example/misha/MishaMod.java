package com.example.misha;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.passive.CatEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.DyeColor;

import static net.minecraft.server.command.CommandManager.literal;

public final class MishaMod implements ModInitializer {
    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
            dispatcher.register(literal("misha").executes(context -> {
                ServerPlayerEntity player = context.getSource().getPlayerOrThrow();
                ServerWorld world = (ServerWorld) player.getEntityWorld();

                CatEntity cat = EntityType.CAT.create(world, SpawnReason.COMMAND);
                if (cat == null) {
                    context.getSource().sendError(Text.literal("Не получилось призвать Мишу."));
                    return 0;
                }

                cat.refreshPositionAndAngles(
                    player.getX() + 1.0,
                    player.getY(),
                    player.getZ(),
                    player.getYaw(),
                    0.0F
                );
                cat.setCustomName(Text.literal("Миша"));
                cat.setCustomNameVisible(true);
                cat.setTamed(true, true);
                cat.setOwner(player);
                cat.setCollarColor(DyeColor.YELLOW);
                cat.setSitting(false);

                if (!world.spawnEntity(cat)) {
                    context.getSource().sendError(Text.literal("Не получилось призвать Мишу."));
                    return 0;
                }

                context.getSource().sendFeedback(
                    () -> Text.literal("Миша появилась рядом и уже готова идти с тобой!"),
                    false
                );
                return 1;
            }))
        );
    }
}
