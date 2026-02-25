package api;

import java.util.List;

public class RaceResponse {

    public List<AbilityBonus> ability_bonuses;

    public static class AbilityBonus {
        public int bonus;
        public Ability ability_score;
    }

    public static class Ability {
        public String index;
        public String name;
    }
}