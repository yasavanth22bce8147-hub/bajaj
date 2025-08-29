import java.util.*;

public class ProcessApi {
    public static void main(String[] args) {
        // Example input
        List<String> data = Arrays.asList("a", "1", "334", "4", "R", "$");

        Map<String, Object> response = processData(data);

        // Print JSON-style response
        System.out.println(toJson(response));
    }

    public static Map<String, Object> processData(List<String> data) {
        List<String> odd = new ArrayList<>();
        List<String> even = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specials = new ArrayList<>();
        int sum = 0;
        StringBuilder concat = new StringBuilder();

        for (String item : data) {
            if (item.matches("-?\\d+")) { // numeric
                int num = Integer.parseInt(item);
                sum += num;
                if (num % 2 == 0) {
                    even.add(item);
                } else {
                    odd.add(item);
                }
            } else if (item.matches("^[a-zA-Z]+$")) { // alphabets
                alphabets.add(item.toUpperCase());
                concat.append(item);
            } else { // special
                specials.add(item);
            }
        }

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("is_success", true);
        response.put("user_id", "john_doe_17091999");
        response.put("email", "john@xyz.com");
        response.put("roll_number", "ABCD123");
        response.put("odd_numbers", odd);
        response.put("even_numbers", even);
        response.put("alphabets", alphabets);
        response.put("special_characters", specials);
        response.put("sum", String.valueOf(sum));
        response.put("concat_string", new StringBuilder(concat.toString()).reverse().toString());

        return response;
    }

    // Simple JSON serializer (works for this structure only)
    public static String toJson(Object obj) {
        if (obj instanceof Map) {
            StringBuilder sb = new StringBuilder("{");
            Map<?, ?> map = (Map<?, ?>) obj;
            int i = 0;
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                if (i++ > 0) sb.append(",");
                sb.append("\"").append(entry.getKey()).append("\":");
                sb.append(toJson(entry.getValue()));
            }
            sb.append("}");
            return sb.toString();
        } else if (obj instanceof List) {
            StringBuilder sb = new StringBuilder("[");
            List<?> list = (List<?>) obj;
            for (int i = 0; i < list.size(); i++) {
                if (i > 0) sb.append(",");
                sb.append(toJson(list.get(i)));
            }
            sb.append("]");
            return sb.toString();
        } else if (obj instanceof String) {
            return "\"" + obj + "\"";
        } else {
            return String.valueOf(obj);
        }
    }
}
