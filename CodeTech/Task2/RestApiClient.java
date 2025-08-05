import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class RestApiClient {

    public static void main(String[] args) {
        try {
            // Step 1: Create URL object
            URL url = new URL("https://jsonplaceholder.typicode.com/users/1");

            // Step 2: Open connection
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            // Step 3: Read response
            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String inputLine;
            StringBuilder response = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            // Step 4: Print raw JSON (for reference)
            System.out.println("📦 Raw JSON Response:\n" + response.toString());

            // Step 5: Manually extract fields from JSON (no external library)
            String json = response.toString();

            // Extract name
            String name = extractValue(json, "name");
            // Extract email
            String email = extractValue(json, "email");
            // Extract city
            String city = extractNestedValue(json, "address", "city");

            // Step 6: Display in structured format
            System.out.println("\n📋 User Details:");
            System.out.println("Name  : " + name);
            System.out.println("Email : " + email);
            System.out.println("City  : " + city);

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    // Helper to extract simple key-value
    public static String extractValue(String json, String key) {
        int index = json.indexOf("\"" + key + "\":");
        if (index == -1) return "Not Found";
        int start = json.indexOf("\"", index + key.length() + 3) + 1;
        int end = json.indexOf("\"", start);
        return json.substring(start, end);
    }

    // Helper to extract nested field (like address.city)
    public static String extractNestedValue(String json, String parent, String child) {
        int parentIndex = json.indexOf("\"" + parent + "\":");
        int childIndex = json.indexOf("\"" + child + "\":", parentIndex);
        if (childIndex == -1) return "Not Found";
        int start = json.indexOf("\"", childIndex + child.length() + 3) + 1;
        int end = json.indexOf("\"", start);
        return json.substring(start, end);
    }
}
