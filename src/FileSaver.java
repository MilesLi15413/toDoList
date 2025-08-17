import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class FileSaver {
    private final Path path; //Path is an object from java.nio.file, it stores the location of the file

    public FileSaver(String fileName) { //filename = task.txt from main
        this.path = Paths.get(fileName); //method converts string into a path object
    }

    public void save(DateSelector selector) {
        Map<String, Function> data = selector.getDayLists();
        try (BufferedWriter w = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            for (Map.Entry<String, Function> e : data.entrySet()) {
                String day = e.getKey();
                List<String> tasks = e.getValue().getTasks();

                w.write("DAY|" + day);
                w.newLine();
                for (String t : tasks) {
                    // keep it simple; replace newlines in tasks if any
                    w.write("TASK|" + t.replace("\n", " "));
                    w.newLine();
                }
                w.write("ENDDAY");
                w.newLine();
            }
            System.out.println("Tasks saved to " + path.toAbsolutePath());
        } catch (IOException ex) {
            System.out.println("Error saving tasks: " + ex.getMessage());
        }
    }

    public void load(DateSelector selector) {
        selector.getDayLists().clear();

        if (!Files.exists(path)) {
            System.out.println("No saved file yet. Starting fresh.");
            return;
        }

        try (BufferedReader r = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            String currentDay = null;
            List<String> currentTasks = null;

            while ((line = r.readLine()) != null) {
                if (line.startsWith("DAY|")) {
                    // if a previous block didn't end with ENDDAY, finalize it
                    if (currentDay != null) {
                        Function f = new Function(currentDay);
                        f.setTasks(new ArrayList<>(currentTasks));
                        selector.getDayLists().put(currentDay, f);
                    }
                    currentDay = line.substring(4); // after "DAY|"
                    currentTasks = new ArrayList<>();
                } else if (line.startsWith("TASK|")) {
                    if (currentTasks != null) {
                        currentTasks.add(line.substring(5)); // after "TASK|"
                    }
                } else if (line.equals("ENDDAY")) {
                    if (currentDay != null) {
                        Function f = new Function(currentDay);
                        f.setTasks(new ArrayList<>(currentTasks));
                        selector.getDayLists().put(currentDay, f);
                        currentDay = null;
                        currentTasks = null;
                    }
                }
            }

            // handle file ending without ENDDAY
            if (currentDay != null) {
                Function f = new Function(currentDay);
                f.setTasks(new ArrayList<>(currentTasks));
                selector.getDayLists().put(currentDay, f);
            }

            System.out.println("Tasks loaded from " + path.toAbsolutePath());
        } catch (IOException ex) {
            System.out.println("Error loading tasks: " + ex.getMessage());
        }
    }
}
