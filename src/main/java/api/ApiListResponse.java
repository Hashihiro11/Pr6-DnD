package api;

import java.util.List;

public class ApiListResponse {
    public List<ApiRef> results;

    public static class ApiRef {
        public String index;
        public String name;
    }
}