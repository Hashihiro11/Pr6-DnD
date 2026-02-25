package generator;
//11,19
import api.DndService;
import model.Hero;
import util.Dice;

import java.util.*;

public class HeroGenerator {

    private final DndService service = new DndService();

    private static final String[] NAMES = {
            "Aldric", "Borin", "Cedric", "Dorian", "Elric",
            "Faelar", "Garrick", "Hadrian", "Isen", "Jareth",
            "Kael", "Loric", "Merric", "Nolan", "Orin",
            "Perrin", "Quinn", "Roderic", "Sylas", "Theron"
    };

    public Hero generate() {

        // 1️⃣ загрузка рас и классов
        List<String> races = service.getAllRaceIndexes();
        List<String> classes = service.getAllClassIndexes();

        // 2️⃣ случайный выбор
        String race = Dice.pickRandom(races);
        String clazz = Dice.pickRandom(classes);

        // 3️⃣ генерация характеристик
        Map<String, Integer> stats = new HashMap<>();
        for (String stat : List.of("STR", "DEX", "CON", "INT", "WIS", "CHA")) {
            stats.put(stat.toUpperCase(), Dice.rollDropLowest(4, 6));
        }

        // 4️⃣ бонусы расы
        Map<String, Integer> bonuses = service.getRaceBonuses(race);
        for (Map.Entry<String, Integer> entry : bonuses.entrySet()) {
            stats.merge(entry.getKey().toUpperCase(), entry.getValue(), Integer::sum);
        }

        // 5️⃣ навыки класса
        List<String> skills = new ArrayList<>(
                Dice.pickRandomN(service.getClassSkills(clazz), 3)
        );

        // 6️⃣ стартовое снаряжение
        List<String> equipment = new LinkedList<>(
                service.getStartingEquipment(clazz)
        );

        // 7️⃣ HP
        int hitDie = service.getClassHitDie(clazz);
        int conMod = (stats.get("CON") - 10) / 2;
        int hp = Math.max(hitDie + conMod, 1); // минимум 1 HP

        // 8️⃣ AC
        int dexMod = (stats.get("DEX") - 10) / 2;
        int ac = Math.max(10 + dexMod, 1); // минимум 1 AC

        // 9️⃣ имя
        String name = Dice.pickRandom(List.of(NAMES));

        // 🔟 создание героя
        return new Hero(
                name,
                race,
                clazz,
                1,
                hp,
                ac,
                stats,
                skills,
                equipment
        );
    }
}