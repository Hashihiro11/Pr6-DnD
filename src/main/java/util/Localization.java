package util;

import java.util.Map;

public class Localization {

    public static final Map<String, String> STATS_RU = Map.of(
            "STR", "Сила",
            "DEX", "Ловкость",
            "CON", "Телосложение",
            "INT", "Интеллект",
            "WIS", "Мудрость",
            "CHA", "Харизма"
    );

    public static String stat(String key) {
        return STATS_RU.getOrDefault(key, key);
    }
}