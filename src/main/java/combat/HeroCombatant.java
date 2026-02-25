package combat;

import model.Hero;
import util.Dice;

public class HeroCombatant implements Combatant {

    private final Hero hero;
    private int currentHp;

    public HeroCombatant(Hero hero) {
        this.hero = hero;
        this.currentHp = hero.getHitPoints();
    }

    @Override
    public String getName() {
        return hero.getName();
    }

    @Override
    public int getCurrentHp() {
        return currentHp;
    }

    @Override
    public int getArmorClass() {
        return hero.getArmorClass();
    }

    @Override
    public int rollAttack() {
        int dex = hero.getStats().getOrDefault("DEX", 10);
        int modifier = (dex - 10) / 2;
        return Dice.roll(20) + modifier;
    }

    @Override
    public int rollDamage() {
        // герой пока бьёт простым d8
        return Dice.roll(8);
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