package combat;

import util.Dice;

public class BattleSimulator {
    private int totalHeroDamage = 0;
    private int totalMonsterDamage = 0;
    private final CombatLog<Combatant> log = new CombatLog<>();

    public CombatLog<Combatant> fight(Combatant hero, Combatant monster) {

        int round = 1;

        // инициатива
        boolean heroFirst = hero.rollAttack() >= monster.rollAttack();

        while (hero.isAlive() && monster.isAlive() && round <= 50) {

            log.log("=== Раунд " + round + " ===");

            if (heroFirst) {
                attack(hero, monster);
                if (monster.isAlive()) {
                    attack(monster, hero);
                }
            } else {
                attack(monster, hero);
                if (hero.isAlive()) {
                    attack(hero, monster);
                }
            }

            log.log("---");
            round++;
        }

        log.log("""
        ╔══════════════════════════════════╗
        ║ ИТОГ СРАЖЕНИЯ                   ║
        ╠══════════════════════════════════╣
        ║ Победитель : %s
        ║ Раундов    : %d
        ║ Урон герой : %d
        ║ Урон враг  : %d
        ╚══════════════════════════════════╝
        """.formatted(
                hero.isAlive() ? hero.getName() : monster.getName(),
                round - 1,
                totalHeroDamage,
                totalMonsterDamage
        ));
        return log;
    }

    private void attack(Combatant attacker, Combatant defender) {

        int roll = attacker.rollAttack();

        log.log("[" + attacker.getName() + "] бросает атаку: "
                + roll + " | AC противника: "
                + defender.getArmorClass());

        if (roll == 1) {
            log.log("→ ПРОМАХ");
            return;
        }

        if (roll >= defender.getArmorClass()) {

            int damage;

            if (roll == 20) {
                damage = attacker.rollDamage() + attacker.rollDamage();
                log.log("→ КРИТИЧЕСКИЙ УДАР");
            } else {
                damage = attacker.rollDamage();
                log.log("→ ПОПАДАНИЕ");
            }

            defender.takeDamage(damage);

            if (attacker instanceof HeroCombatant) {
                totalHeroDamage += damage;
            } else {
                totalMonsterDamage += damage;
            }

            log.log("[" + attacker.getName() + "] наносит "
                    + damage + " урона. HP противника: "
                    + defender.getCurrentHp());
        } else {
            log.log("→ ПРОМАХ");
        }
    }

}