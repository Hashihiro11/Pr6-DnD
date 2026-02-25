package combat;

public interface Combatant {

    String getName();

    int getArmorClass();

    int rollAttack();

    int rollDamage();

    void takeDamage(int damage);

    boolean isAlive();

    int getCurrentHp();
}