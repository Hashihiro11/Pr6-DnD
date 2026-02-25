import api.DndService;
import combat.*;
import generator.HeroGenerator;
import model.Hero;
import model.Monster;
import util.JsonStorage;
import util.Localization;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            // 1. Генерация героя
            HeroGenerator generator = new HeroGenerator();
            Hero hero = generator.generate();

            // 2. Вывод карточки героя
            System.out.println("=== ГЕРОЙ ===");
            System.out.println(hero);

            // 3. Сохранение героя
            JsonStorage<Hero> storage = new JsonStorage<>();
            storage.save(hero, "hero.json");

            // 4. Загрузка случайного монстра
            DndService service = new DndService();
            Monster monster = service.getRandomMonster();

            // 5. Вывод монстра
            System.out.println("""
            👾 ПРОТИВНИК
            Название: %s
            Здоровье: %d
            Класс брони: %d
            Характеристики: %s
            Урон: %s
            """.formatted(
                    monster.getName(),
                    monster.getHitPoints(),
                    monster.getArmorClass(),
                    monster.getStats().isEmpty() ? "{}" : monster.getStats(),
                    monster.getDamageDice()
            ));
            Map<String, Integer> stats = monster.getStats() != null ? monster.getStats() : new HashMap<>();
            stats.forEach((k,v) -> System.out.println("  " + Localization.stat(k) + ": " + v));
            // 6. Вопрос пользователю
            System.out.println("""
            Начать бой?
            1 — Да
            2 — Нет
            """);
            System.out.print("Ваш выбор: ");

            int choice = scanner.nextInt();

            if (choice != 1) {
                System.out.println("Бой отменён.");
                return;
            }

            // 7. Запуск боя
            HeroCombatant heroCombatant = new HeroCombatant(hero);
            MonsterCombatant monsterCombatant = new MonsterCombatant(monster);

            BattleSimulator simulator = new BattleSimulator();
            CombatLog<Combatant> log =
                    simulator.fight(heroCombatant, monsterCombatant);

            // 8. Вывод лога
            log.printAll();

            // 9. Сохранение лога
            log.saveToFile("battle_log.txt");

            System.out.println("\nЛог боя сохранён в battle_log.txt");

        } catch (IOException e) {
            System.out.println("Ошибка работы с файлами: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Ошибка выполнения: " + e.getMessage());
        }
    }
}