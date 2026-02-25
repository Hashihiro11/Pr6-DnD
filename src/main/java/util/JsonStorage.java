package util;
//20
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class JsonStorage<T> {

    private final Gson gson =
            new GsonBuilder().setPrettyPrinting().create();

    // сохранить объект в JSON
    public void save(T object, String filename) throws IOException {
        try (FileWriter writer = new FileWriter(filename)) {
            gson.toJson(object, writer);
        }
    }

    // загрузить объект из JSON
    public T load(String filename, Class<T> type) throws IOException {
        try (FileReader reader = new FileReader(filename)) {
            return gson.fromJson(reader, type);
        }
    }
}