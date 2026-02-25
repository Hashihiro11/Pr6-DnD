package combat;

public class CombatSystem {

    public static void fight(Combatant a, Combatant b) {

        System.out.println("⚔ Бой: " + a.getName() + " vs " + b.getName());

        while (a.isAlive() && b.isAlive()) {

            attack(a, b);
            if (!b.isAlive()) break;

            attack(b, a);
        }

        System.out.println("🏆 Победил: " +
                (a.isAlive() ? a.getName() : b.getName()));
    }

    private static void attack(Combatant attacker, Combatant defender) {

        int roll = attacker.rollAttack();

        if (roll >= defender.getArmorClass()) {
            int damage = attacker.rollDamage();
            defender.takeDamage(damage);
            System.out.println(attacker.getName() + " ударил на " + damage);
        } else {
            System.out.println(attacker.getName() + " промахнулся");
        }
    }
}