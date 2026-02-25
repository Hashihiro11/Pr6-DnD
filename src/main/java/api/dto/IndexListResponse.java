package api.dto;
//14,22
import java.util.List;

public class IndexListResponse {
    public List<Result> results;

    public static class Result {
        public String index;
        public String name;
    }
}