package api;
import api.dto.MonsterResponse;
import model.Monster;
import util.Dice;
import java.util.*;

public class DndService {

    private final DndApiClient client = new DndApiClient();

    public List<String> getAllRaceIndexes() {
        ApiListResponse response = client.get("/races", ApiListResponse.class);
        return response.results.stream()
                .map(r -> r.index)
                .toList();
    }

    public List<String> getAllClassIndexes() {
        ApiListResponse response = client.get("/classes", ApiListResponse.class);
        return response.results.stream()
                .map(r -> r.index)
                .toList();
    }

    public Map<String, Integer> getRaceBonuses(String race) {
        RaceResponse raceData =
                client.get("/races/" + race, RaceResponse.class);

        Map<String, Integer> bonuses = new HashMap<>();
        raceData.ability_bonuses.forEach(b ->
                bonuses.put(b.ability_score.index, b.bonus)
        );
        return bonuses;
    }

    public List<String> getClassSkills(String clazz) {
        ClassResponse data =
                client.get("/classes/" + clazz, ClassResponse.class);

        return data.proficiencies.stream()
                .filter(p -> p.index.startsWith("skill-"))
                .map(p -> p.name)
                .toList();
    }

    public List<String> getStartingEquipment(String clazz) {
        EquipmentResponse data =
                client.get("/classes/" + clazz + "/starting-equipment",
                        EquipmentResponse.class);

        return data.starting_equipment.stream()
                .map(e -> e.equipment.name)
                .toList();
    }

    public int getClassHitDie(String clazz) {
        ClassResponse data =
                client.get("/classes/" + clazz, ClassResponse.class);
        return data.hit_die;
    }

    public Monster getRandomMonster() {

        ApiListResponse list =
                client.get("/monsters", ApiListResponse.class);

        String index = Dice.pickRandom(
                list.results.stream().map(r -> r.index).toList()
        );

        MonsterResponse data =
                client.get("/monsters/" + index, MonsterResponse.class);

        // HP
        int hp = data.hit_points;

        // AC


        // характеристики
        Map<String, Integer> stats = new HashMap<>();
        if (data.stats != null) {
            data.stats.forEach(s -> {
                if (s != null && s.ability_score != null && s.ability_score.index != null) {
                    stats.put(s.ability_score.index.toUpperCase(), s.value);;
                }
            });
        }

        // урон
        String damageDice = "1d4";
        if (!data.actions.isEmpty()
                && data.actions.get(0).damage != null
                && !data.actions.get(0).damage.isEmpty()) {
            damageDice = data.actions.get(0).damage.get(0).damage_dice;
        }

        // AC
        int ac = data.armor_class.isEmpty() ? 10 : data.armor_class.get(0).value;

        return new Monster(data.name,
                data.index,
                data.challenge_rating,
                data.hit_points,
                ac,
                stats,
                damageDice);
    }
}