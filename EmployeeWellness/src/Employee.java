import java.time.LocalDate;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.io.Serializable;


public class Employee implements Serializable  {
	
	private static final long serialVersionUID = 1L;
	
    private String name;
    private String username;
    private int id;

    private String mood;
    private LocalDate lastCheckIn;
    private int checkInCount;

    private List<String> notes = new ArrayList<>();
    private List<String> checkInNotes = new ArrayList<>();
    private List<String> journal = new ArrayList<>();
    private List<MoodEntry> moodHistory = new ArrayList<>();
    private List<Goal> goals = new ArrayList<>();

    // Constructor
    public Employee(String name, int id, String username) {
        this.name = name;
        this.id = id;
        this.username = username;
    }

    // Basic Getters
    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    // Mood Handling
    public void setMood(String mood) {
        this.mood = mood;
        this.lastCheckIn = LocalDate.now();
        this.checkInCount++;
        moodHistory.add(new MoodEntry(LocalDate.now(), mood));
    }

    public boolean hasCheckedInToday() {
        return lastCheckIn != null && lastCheckIn.equals(LocalDate.now());
    }

    public String getMoodJournalPrompt() {
        if (mood == null) return "How are you feeling today?";

        switch (mood.toLowerCase()) {
            case "happy":
                return "What made you feel happy today?";
            case "stressed":
                return "What’s causing stress right now? How can you relieve it?";
            case "sad":
                return "Can you describe what’s making you feel sad?";
            case "excited":
                return "What are you looking forward to?";
            case "angry":
                return "What triggered your anger and how did you respond?";
            default:
                return "Reflect on how you're feeling today.";
        }
    }

    public void viewMoodHistory() {
        if (moodHistory.isEmpty()) {
            System.out.println("No mood history yet.");
        } else {
            System.out.println("\n--- Mood History ---");
            for (MoodEntry entry : moodHistory) {
                System.out.println(entry);
            }
            System.out.println("---------------------");
        }
    }

    public void viewMostCommonMood() {
        if (moodHistory.isEmpty()) {
            System.out.println("No mood data available.");
            return;
        }

        Map<String, Integer> moodCount = new HashMap<>();
        for (MoodEntry entry : moodHistory) {
            moodCount.put(entry.getMood(), moodCount.getOrDefault(entry.getMood(), 0) + 1);
        }

        String mostCommon = null;
        int max = 0;
        for (Map.Entry<String, Integer> entry : moodCount.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                mostCommon = entry.getKey();
            }
        }

        System.out.println("Most frequent mood: " + mostCommon + " (" + max + " times)");
    }

    // Journal Handling
    public void addJournalEntry(String entry) {
        journal.add(entry);
        saveJournalToFile();
        System.out.println("📝 Journal entry saved.");
    }

    public void saveJournalToFile() {
        String filename = "journal_" + id + ".txt";

        try (FileWriter writer = new FileWriter(filename, false)) {
            for (String entry : journal) {
                writer.write(entry + "\n");
            }
            System.out.println("🗂️ Journal saved to " + filename);
        } catch (IOException e) {
            System.out.println("❌ Error saving journal: " + e.getMessage());
        }
    }

    public void viewJournalEntries() {
        if (journal.isEmpty()) {
            System.out.println("No journal entries yet.");
        } else {
            System.out.println("\n--- Your Journal Entries ---");
            for (int i = 0; i < journal.size(); i++) {
                System.out.println((i + 1) + ". " + journal.get(i));
            }
            System.out.println("-----------------------------");
        }
    }

    // Check-in Notes
    public void addCheckInNote(String note) {
        notes.add(note);
    }

    public List<String> getCheckInNotes() {
        return notes;
    }

    // Goals Feature
    public void addGoal(String goalDescription) {
        goals.add(new Goal(goalDescription));
    }

    public void showGoals() {
        if (goals.isEmpty()) {
            System.out.println("No goals yet.");
        } else {
            System.out.println("Your Wellness Goals:");
            for (int i = 0; i < goals.size(); i++) {
                System.out.println((i + 1) + ". " + goals.get(i));
            }
        }
    }

    public void markGoalCompleted(int index) {
        if (index >= 0 && index < goals.size()) {
            goals.get(index).markCompleted();
            System.out.println("Goal marked as completed!");
        } else {
            System.out.println("Invalid goal number.");
        }
    }

    public int getGoalCount() {
        return goals.size();
    }

    // Dashboard
    public void showDashboard() {
        System.out.println("\n--- Wellness Dashboard ---");
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Current Mood: " + (mood == null ? "Not set" : mood));
        System.out.println("Last Check-In: " + (lastCheckIn == null ? "N/A" : lastCheckIn));
        System.out.println("Total Check-Ins: " + checkInCount);
        System.out.println("---------------------------");
    }

    @Override
    public String toString() {
        return "Employee[ID: " + id + ", Name: " + name + ", Mood: " + mood + "]";
    }
}
