package model;
//5
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Repository<T extends Entity> {
    //определяет индекс роли, быстрее чем список список и удобно искать по айди
    private final Map<String, T> storage = new HashMap<>();

    public void save(T entity) {
        storage.put(entity.getIndex(), entity);
        //класс не знает кто перед ним герой или монстря. важно есть ли гет индекс
    }

    public T findById(String id) {
        return storage.get(id);
    }

    public List<T> findAll() {
        return new ArrayList<>(storage.values());
        // по заданию нужен лист
    }
}
