import java.io.*;
import java.util.Map;

public class DataManager {

    private static final String DATA_FILE = "employees.dat";

    // Save employee data map to file
    public static void saveData(Map<Integer, Employee> employeeMap) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(employeeMap);
            System.out.println("Data saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // Load employee data map from file
    @SuppressWarnings("unchecked")
    public static Map<Integer, Employee> loadData() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            return (Map<Integer, Employee>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("Data file not found, starting fresh.");
            return null;
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data: " + e.getMessage());
            return null;
        }
    }
}
