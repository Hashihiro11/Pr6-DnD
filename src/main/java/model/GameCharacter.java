package model;

import java.util.List;
import java.util.Map;

public abstract class GameCharacter implements Entity {

    protected String name;
    protected Map<String, Integer> stats;
    protected List<String> skills;
    protected List<String> equipment;
    protected int hitPoints;
    protected int armorClass;

    protected GameCharacter(String name,
                            Map<String, Integer> stats,
                            List<String> skills,
                            List<String> equipment,
                            int hitPoints,
                            int armorClass) {
        this.name = name;
        this.stats = stats;
        this.skills = skills;
        this.equipment = equipment;
        this.hitPoints = hitPoints;
        this.armorClass = armorClass;
    }

    public String getName() { return name; }
    public int getHitPoints() { return hitPoints; }
    public int getArmorClass() { return armorClass; }
    public Map<String, Integer> getStats() { return stats; }
    @Override
    public String getIndex() {
        return name.toLowerCase().replace(" ", "-");
    }

}