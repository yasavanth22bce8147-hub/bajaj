import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.*;
import java.net.InetSocketAddress;
import java.util.*;

public class ProcessApiServer {

    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/process", new ProcessHandler());
        server.setExecutor(null);
        System.out.println("Server started at http://localhost:8080/process");
        server.start();
    }

    static class ProcessHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!exchange.getRequestMethod().equalsIgnoreCase("POST")) {
                exchange.sendResponseHeaders(405, -1); // Method Not Allowed
                return;
            }

            InputStream is = exchange.getRequestBody();
            String body = new String(is.readAllBytes());
            // Expecting {"data":["a","1","334","4","R","$"]}

            List<String> data = parseData(body);

            Map<String, Object> response = processData(data);
            String jsonResponse = toJson(response);

            exchange.getResponseHeaders().set("Content-Type", "application/json");
            byte[] respBytes = jsonResponse.getBytes();
            exchange.sendResponseHeaders(200, respBytes.length);
            OutputStream os = exchange.getResponseBody();
            os.write(respBytes);
            os.close();
        }
    }

    // Very simple parser: extracts array values from {"data":[...]}
    private static List<String> parseData(String body) {
        List<String> result = new ArrayList<>();
        int start = body.indexOf("[");
        int end = body.indexOf("]");
        if (start >= 0 && end > start) {
            String arr = body.substring(start + 1, end);
            for (String item : arr.split(",")) {
                item = item.trim().replaceAll("^\"|\"$", "");
                if (!item.isEmpty()) result.add(item);
            }
        }
        return result;
    }

    private static Map<String, Object> processData(List<String> data) {
        List<String> odd = new ArrayList<>();
        List<String> even = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specials = new ArrayList<>();
        int sum = 0;
        StringBuilder concat = new StringBuilder();

        for (String item : data) {
            if (item.matches("-?\\d+")) {
                int num = Integer.parseInt(item);
                sum += num;
                if (num % 2 == 0) even.add(item);
                else odd.add(item);
            } else if (item.matches("^[a-zA-Z]+$")) {
                alphabets.add(item.toUpperCase());
                concat.append(item);
            } else {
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

    private static String toJson(Object obj) {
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
