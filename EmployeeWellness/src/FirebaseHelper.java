import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.net.HttpURLConnection;
import java.net.URL;

public class FirebaseHelper {
    private static final String DATABASE_URL = "https://your-project-id.firebaseio.com/";
    private static final Gson gson = new Gson();

    public static void saveEmployee(Employee emp) {
        try {
            URL url = new URL(DATABASE_URL + "employees/" + emp.getUsername() + ".json");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("PUT");
            conn.setRequestProperty("Content-Type", "application/json; utf-8");
            conn.setDoOutput(true);

            String json = gson.toJson(emp);
            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = json.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            int code = conn.getResponseCode();
            System.out.println("Firebase Save Response: " + code);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean verifyLogin(String username, String password) {
        try {
            URL url = new URL(DATABASE_URL + "employees/" + username + ".json");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Content-Type", "application/json");

            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = in.readLine()) != null) {
                response.append(line);
            }
            in.close();

            if (response.toString().equals("null")) return false;

            Employee emp = gson.fromJson(response.toString(), Employee.class);
            return emp != null && password.equals(users.get(emp.getUsername()));
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static Employee getEmployee(String username) {
        try {
            URL url = new URL(DATABASE_URL + "employees/" + username + ".json");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Content-Type", "application/json");

            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = in.readLine()) != null) {
                response.append(line);
            }
            in.close();

            return gson.fromJson(response.toString(), Employee.class);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
