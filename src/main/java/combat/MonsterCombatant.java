package combat;

import model.Monster;
import util.Dice;

public class MonsterCombatant implements Combatant {

    private final Monster monster;
    private int currentHp;

    public MonsterCombatant(Monster monster) {
        this.monster = monster;
        this.currentHp = monster.getHitPoints();
    }

    @Override
    public String getName() {
        return monster.getName();
    }

    @Override
    public int getCurrentHp() {
        return currentHp;
    }

    @Override
    public int getArmorClass() {
        return monster.getArmorClass();
    }

    @Override
    public int rollAttack() {
        int dex = 10;
        if (monster.getStats() != null) {
            dex = monster.getStats().getOrDefault("DEX", 10);
        }
        int modifier = (dex - 10) / 2;
        return Dice.roll(20) + modifier;
    }

    @Override
    public int rollDamage() {
        String dice = monster.getDamageDice(); // пример: "2d6+3"
        int damage = 0;

        // Разделяем "2d6" и бонус "+3"
        String[] plusSplit = dice.split("\\+");
        String dicePart = plusSplit[0]; // "2d6"
        int bonus = 0;
        if (plusSplit.length > 1) {
            bonus = Integer.parseInt(plusSplit[1]);
        }

        // Разделяем количество кубиков и стороны "2d6" -> [2,6]
        String[] parts = dicePart.split("d");
        int count = Integer.parseInt(parts[0]);
        int sides = Integer.parseInt(parts[1]);

        for (int i = 0; i < count; i++) {
            damage += Dice.roll(sides);
        }

        damage += bonus;
        return damage;
    }

    @Override
    public void takeDamage(int damage) {
        currentHp -= damage;
        if (currentHp < 0) currentHp = 0;
    }

    @Override
    public boolean isAlive() {
        return currentHp > 0;
    }
}