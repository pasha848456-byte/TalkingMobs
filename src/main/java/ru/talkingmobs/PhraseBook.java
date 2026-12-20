package ru.talkingmobs;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.skeleton.Skeleton;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.entity.animal.cow.Cow;
import net.minecraft.world.entity.animal.pig.Pig;
import net.minecraft.world.entity.animal.sheep.Sheep;

import java.util.List;
import java.util.Random;

public final class PhraseBook {
    private PhraseBook() {}

    public static String randomLine(Mob mob, String event, Random random) {
        List<String> lines = linesFor(mob, event);
        if (lines.isEmpty()) lines = genericLines(event);
        return lines.get(random.nextInt(lines.size()));
    }

    private static List<String> linesFor(Mob mob, String event) {
        if (mob instanceof Creeper) {
            return switch (event) {
                case "meet" -> List.of("Привет... красивый дом у тебя.", "Не бойся, я почти не взрываюсь.", "Можно я подойду поближе?");
                case "attack" -> List.of("ОБНИМАШКИ!", "Это будет громко!", "Я предупреждал... ну почти.");
                case "hurt" -> List.of("Эй! Осторожнее с зелёной кожей!", "Да больно же!", "За что?! Я просто стоял!");
                case "death" -> List.of("Передай всем, что я был красивым...", "Кажется, я сейчас хлопну...");
                default -> List.of("Тс-с-с... я думаю.", "У меня есть одна взрывная идея.");
            };
        }
        if (mob instanceof Zombie) {
            return switch (event) {
                case "meet" -> List.of("Бра-а-ат, есть чего перекусить?", "О, живой! Не переживай...", "Подожди, я медленно думаю.");
                case "attack" -> List.of("Иди сюда, обниму!", "Мозги на ужин!", "Не убегай, я только разогрелся!");
                case "hurt" -> List.of("Ай! Я вообще-то неживой!", "Эй, так нечестно!", "Моя рука! Хотя ладно...");
                case "death" -> List.of("Я ещё вернусь... наверное.", "Передайте скелету, что он мне должен.");
                default -> List.of("У-у-у... где мой обед?", "Кто выключил ночь?", "Мозги-и-и...");
            };
        }
        if (mob instanceof Skeleton) {
            return switch (event) {
                case "meet" -> List.of("Стой ровно, проверю меткость.", "У меня для тебя есть стрела.", "Не двигайся. Хотя двигайся.");
                case "attack" -> List.of("Цель захвачена!", "Лови подарочек!", "Я тренировался целых три минуты!");
                case "hurt" -> List.of("Осторожно! Я из костей!", "Ай, по рёбрам!", "Ты сломал мне настроение.");
                case "death" -> List.of("Кости целы? Уже нет...", "Скажи криперу, что он мне нравился.");
                default -> List.of("Кто-нибудь видел мои стрелы?", "Скелет без лука — просто кучка костей.");
            };
        }
        if (mob instanceof Cow) {
            return switch (event) {
                case "meet" -> List.of("Му-у! Опять фермер пришёл.", "У тебя случайно нет травы?", "Молоко сегодня по записи.");
                case "hurt" -> List.of("Му-у! Не щипай!", "Я вообще-то мирная!", "За что корову обижать?");
                case "death" -> List.of("Передай телёнку, что я его люблю...");
                default -> List.of("Му-у-у.", "На ферме сегодня спокойно.", "Я думаю о траве.");
            };
        }
        if (mob instanceof Pig) {
            return switch (event) {
                case "meet" -> List.of("Хрю! Зарплату мне!", "У тебя есть морковка?", "На свинью я не похож, я личность!");
                case "hurt" -> List.of("Хрю! Это было грубо!", "Моё настроение испорчено!", "Я пожалуюсь фермеру!");
                case "death" -> List.of("Хрю... не забывай кормить животных...");
                default -> List.of("Хрю-хрю. Хороший день.", "Кто украл мою морковку?");
            };
        }
        if (mob instanceof Sheep) {
            return switch (event) {
                case "meet" -> List.of("Шерсть не трогай!", "Бе-е-е! У тебя ножницы?", "Я сегодня пушистая знаменитость.");
                case "hurt" -> List.of("Бе-е! Больно!", "Только не стриги меня!", "Моя причёска!");
                case "death" -> List.of("Береги мою шерсть...");
                default -> List.of("Бе-е-е.", "Я самая модная овца на лугу.");
            };
        }
        return genericLines(event);
    }

    private static List<String> genericLines(String event) {
        return switch (event) {
            case "meet" -> List.of("О, привет, игрок!", "Ты кто такой?", "Опять приключения?");
            case "attack" -> List.of("Получай!", "Не подходи!", "Я тебя заметил!");
            case "hurt" -> List.of("Ай! Больно!", "За что ты меня?", "Так, это уже личное!");
            case "death" -> List.of("Это конец...", "Увидимся в следующем мире...");
            default -> List.of("Какой сегодня странный день.", "Я что-то хотел сказать...", "Привет из кубического мира!");
        };
    }
}
