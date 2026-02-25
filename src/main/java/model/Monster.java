package model;
//4,9,21

import java.util.Map;

public class Monster implements Entity {

    private String name;
    private String index;
    private double challengeRating;
    private int hitPoints;
    private int armorClass;
    private Map<String, Integer> stats;
    private String damageDice; // например "2d6"

    public Monster(String name,
                   String index,
                   double challengeRating,
                   int hitPoints,
                   int armorClass,
                   Map<String, Integer> stats,
                   String damageDice) {

        this.name = name;
        this.index = index;
        this.challengeRating = challengeRating;
        this.hitPoints = hitPoints;
        this.armorClass = armorClass;
        this.stats = stats;
        this.damageDice = damageDice;
    }
    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getIndex() {
        return index;
    }

    public double getChallengeRating() {
        return challengeRating;
    }

    public int getHitPoints() {
        return hitPoints;
    }

    public int getArmorClass() {
        return armorClass;
    }

    public Map<String, Integer> getStats() {
        return stats;
    }

    public String getDamageDice() {
        return damageDice;
    }



}