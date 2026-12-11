import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private static final Scanner in = new Scanner(System.in);
    private static final Map<Integer, Student> students = new LinkedHashMap<>();
    private static final Storage storage = new FileStorage("students.txt");
    private static final Storage backup = new FileStorage("students_backup.txt");
    private static Thread backupThread;

    public static void main(String[] args) {
        try {
            for (Student s : storage.load()) students.put(s.getId(), s);
        } catch (IOException e) {
            System.out.println("Could not read students.txt: " + e.getMessage());
            return; // stop so existing data is not overwritten
        }

        try {
            while (true) {
                System.out.println("\n===== Student Management System =====");
                System.out.println("1. Add  2. View All  3. Search  4. Update  5. Delete  6. Exit");
                switch (readInt("Choice: ", 1, 6)) {
                    case 1 -> add();
                    case 2 -> viewAll();
                    case 3 -> search();
                    case 4 -> update();
                    case 5 -> delete();
                    case 6 -> { exit(); return; }
                }
            }
        } catch (NoSuchElementException e) {
            System.out.println("\nInput closed.");
            exit();
        }
    }

    private static void add() {
        int id = readInt("ID: ", 1, 999999);
        if (students.containsKey(id)) {
            System.out.println("ID already exists.");
            return;
        }
        students.put(id, new Student(id, readText("Name: "), readInt("Age: ", 1, 100),
                readText("Course: "), readMarks()));
        persist();
        System.out.println("Student added.");
    }

    private static void viewAll() {
        if (students.isEmpty()) System.out.println("No records.");
        for (Person p : students.values()) System.out.println(p.details());
    }

    private static Student find() {
        Student s = students.get(readInt("ID: ", 1, 999999));
        if (s == null) System.out.println("Student not found.");
        return s;
    }

    private static void search() {
        Student s = find();
        if (s != null) System.out.println(s.details());
    }

    private static void update() {
        Student s = find();
        if (s == null) return;
        s.setName(readText("New name: "));
        s.setAge(readInt("New age: ", 1, 100));
        s.setCourse(readText("New course: "));
        s.setMarks(readMarks());
        persist();
        System.out.println("Student updated.");
    }

    private static void delete() {
        Student s = find();
        if (s == null) return;
        students.remove(s.getId());
        persist();
        System.out.println("Student deleted.");
    }

    // Saves the main file, then writes a backup on a separate thread.
    private static void persist() {
        try {
            storage.save(students.values());
        } catch (IOException e) {
            System.out.println("Save failed: " + e.getMessage());
            return;
        }
        waitForBackup();
        List<Student> snapshot = new ArrayList<>(students.values());
        backupThread = new Thread(() -> {
            try {
                backup.save(snapshot);
            } catch (IOException e) {
                System.out.println("Backup failed: " + e.getMessage());
            }
        });
        backupThread.start();
    }

    private static void waitForBackup() {
        if (backupThread == null) return;
        try {
            backupThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private static void exit() {
        waitForBackup();
        System.out.println("Goodbye!");
    }

    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int n = Integer.parseInt(in.nextLine().trim());
                if (n >= min && n <= max) return n;
            } catch (NumberFormatException e) {
                // message below
            }
            System.out.println("Enter a number from " + min + " to " + max + ".");
        }
    }

    private static double readMarks() {
        while (true) {
            System.out.print("Marks: ");
            try {
                double m = Double.parseDouble(in.nextLine().trim());
                if (m >= 0 && m <= 100) return m;
            } catch (NumberFormatException e) {
                // message below
            }
            System.out.println("Enter marks from 0 to 100.");
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = in.nextLine().trim();
            if (!text.isEmpty() && !text.contains(",")) return text;
            System.out.println("Cannot be empty or contain commas.");
        }
    }
}
