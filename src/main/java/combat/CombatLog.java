package combat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CombatLog<T extends Combatant> {

    private final List<String> entries = new ArrayList<>();

    public void log(String message) {
        entries.add(message);
    }

    public void printAll() {
        entries.forEach(System.out::println);
    }

    public void saveToFile(String filename) throws IOException {
        Files.write(Path.of(filename), entries);
    }
}