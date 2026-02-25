package api.dto;

import java.util.List;

public class MonsterResponse {

    public String index;
    public String name;
    public int hit_points;
    public List<ArmorClass> armor_class;
    public List<Stat> stats;
    public List<Action> actions;
    public double challenge_rating;

    public static class ArmorClass {
        public int value;
    }

    public static class Stat {
        public int value;
        public Ability ability_score;
    }

    public static class Ability {
        public String index;
    }

    public static class Action {
        public List<Damage> damage;
    }

    public static class Damage {
        public String damage_dice;
    }
}