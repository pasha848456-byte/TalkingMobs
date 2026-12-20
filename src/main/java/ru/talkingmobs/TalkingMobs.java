package ru.talkingmobs;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

public class TalkingMobs implements ModInitializer {
    private static final Random RANDOM = new Random();
    private static final Map<UUID, Long> LAST_SPOKE = new HashMap<>();
    private static final Map<UUID, NameSnapshot> TEMP_NAMES = new HashMap<>();

    @Override
    public void onInitialize() {
        ServerLivingEntityEvents.AFTER_DAMAGE.register((entity, source, baseDamage, damage, blocked) -> {
            if (entity instanceof Mob mob) {
                speak(mob, "hurt");
            }

            Entity attacker = source.getEntity();
            if (attacker instanceof Mob mob && entity instanceof Player) {
                speak(mob, "attack");
            }
        });

        ServerLivingEntityEvents.AFTER_DEATH.register((entity, source) -> {
            if (entity instanceof Mob mob) {
                speak(mob, "death", true);
            }
        });

        ServerTickEvents.END_WORLD_TICK.register(world -> {
            long now = world.getGameTime();

            // Возвращаем мобам их обычные имена после короткого облачка-реплики.
            TEMP_NAMES.entrySet().removeIf(entry -> {
                if (now < entry.getValue().expiresAt()) return false;
                Entity found = world.getEntity(entry.getKey());
                if (found instanceof LivingEntity living) {
                    living.setCustomName(entry.getValue().oldName());
                    living.setCustomNameVisible(entry.getValue().wasVisible());
                }
                return true;
            });

            // Проверяем мобов рядом с игроками: встреча и случайные реплики.
            for (Player player : world.players()) {
                List<Mob> nearby = world.getEntitiesOfClass(
                        Mob.class, player.getBoundingBox().inflate(12.0),
                        mob -> mob.isAlive()
                );

                for (Mob mob : nearby) {
                    long last = LAST_SPOKE.getOrDefault(mob.getUUID(), Long.MIN_VALUE / 2);
                    if (now - last < 100) continue; // минимум 5 секунд между фразами

                    if (mob.distanceToSqr(player) <= 64.0 && RANDOM.nextInt(100) == 0) {
                        speak(mob, "meet");
                    } else if (RANDOM.nextInt(2400) == 0) {
                        speak(mob, "random");
                    }
                }
            }
        });

        System.out.println("[Talking Mobs] Мод загружен!");
    }

    private static void speak(Mob mob, String event) {
        speak(mob, event, false);
    }

    private static void speak(Mob mob, String event, boolean allowDead) {
        if (!(mob.level() instanceof ServerLevel world)) return;
        if (!allowDead && !mob.isAlive()) return;

        long now = world.getGameTime();
        long last = LAST_SPOKE.getOrDefault(mob.getUUID(), Long.MIN_VALUE / 2);
        if (now - last < 100) return;

        String line = PhraseBook.randomLine(mob, event, RANDOM);
        if (line == null || line.isBlank()) return;

        LAST_SPOKE.put(mob.getUUID(), now);

        String mobName = mob.getType().getDescription().getString();
        Component chatLine = Component.literal("§6[" + mobName + "] §f" + line);
        world.getServer().getPlayerList().broadcastSystemMessage(chatLine, false);

        // Временное имя моба используется как простое текстовое облачко над головой.
        UUID id = mob.getUUID();
        NameSnapshot old = TEMP_NAMES.get(id);
        if (old == null) {
            TEMP_NAMES.put(id, new NameSnapshot(mob.getCustomName(),
                    mob.isCustomNameVisible(), now + 50));
        } else {
            TEMP_NAMES.put(id, new NameSnapshot(old.oldName(), old.wasVisible(), now + 50));
        }
        mob.setCustomName(Component.literal(line));
        mob.setCustomNameVisible(true);
    }

    private record NameSnapshot(Component oldName, boolean wasVisible, long expiresAt) {}
}
