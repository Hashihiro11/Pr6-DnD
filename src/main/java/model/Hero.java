package model;

import java.util.List;
import java.util.Map;

public class Hero extends GameCharacter {

    private final int level;
    private final String raceName;
    private final String className;

    public Hero(String name,
                String raceName,
                String className,
                int level,
                int hitPoints,
                int armorClass,
                Map<String, Integer> stats,
                List<String> skills,
                List<String> equipment) {

        super(name, stats, skills, equipment, hitPoints, armorClass);
        this.level = level;
        this.raceName = raceName;
        this.className = className;
    }

    public int getLevel() { return level; }
    public String getRaceName() { return raceName; }
    public String getClassName() { return className; }
    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append("🧙 ГЕРОЙ\n");
        sb.append("Имя: ").append(name).append("\n");
        sb.append("Раса: ").append(raceName).append("\n");
        sb.append("Класс: ").append(className).append("\n");
        sb.append("Уровень: ").append(level).append("\n");
        sb.append("Здоровье: ").append(hitPoints).append("\n");
        sb.append("Класс брони: ").append(armorClass).append("\n");
        sb.append("Характеристики:\n");

        stats.forEach((k, v) ->
                sb.append("  ")
                        .append(util.Localization.stat(k))
                        .append(": ")
                        .append(v)
                        .append("\n")
        );

        sb.append("Навыки: ").append(skills).append("\n");
        sb.append("Снаряжение: ").append(equipment).append("\n");

        return sb.toString();
    }
}