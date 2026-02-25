package api.dto;
//16
import java.util.List;

public class ProficiencyResponse {

    public List<Proficiency> results;

    public static class Proficiency {
        public String name;
        public String index;
    }
}