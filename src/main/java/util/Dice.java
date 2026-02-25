package util;

import java.util.*;

public class Dice {

    public static int roll(int sides) {
        return new Random().nextInt(sides) + 1;
    }

    public static int rollDropLowest(int count, int sides) {
        List<Integer> rolls = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            rolls.add(roll(sides));
        }
        rolls.remove(Collections.min(rolls));
        return rolls.stream().mapToInt(Integer::intValue).sum();
    }

    public static <T> T pickRandom(List<T> list) {
        return list.get(new Random().nextInt(list.size()));
    }

    public static <T> List<T> pickRandomN(List<T> list, int n) {
        List<T> copy = new ArrayList<>(list);
        Collections.shuffle(copy);
        return new ArrayList<>(copy.subList(0, Math.min(n, copy.size())));
    }
}