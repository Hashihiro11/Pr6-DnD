package api;

import java.util.List;

public class EquipmentResponse {

    public List<Item> starting_equipment;

    public static class Item {
        public Equipment equipment;
    }

    public static class Equipment {
        public String name;
    }
}