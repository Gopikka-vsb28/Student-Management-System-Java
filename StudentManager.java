
import java.util.*;
import java.io.*;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();
    private HashMap<Integer, Student> studentMap = new HashMap<>();
    private HashSet<Integer> studentIds = new HashSet<>();

    private final String FILE_NAME = "data/students.txt";

    // Add student
    public void addStudent(int id, String name, int age, double marks) {
        if (id <= 0 || name == null || name.trim().isEmpty()
                || age <= 0 || marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Invalid student details.");
        }

        if (!studentIds.add(id)) {
            throw new IllegalArgumentException("Student ID already exists!");
        }

        Student student = new Student(id, name, age, marks);
        students.add(student);
        studentMap.put(id, student);

        System.out.println("Student added successfully!");
    }

    // Method overloading
    public void addStudent(Student student) {
        addStudent(student.getId(), student.getName(),
                student.getAge(), student.getMarks());
    }

    // View all students
    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student student : students) {
            student.displayStudent();
        }
    }

    // Search student
    public void searchStudent(int id) {
        Student student = studentMap.get(id);

        if (student == null) {
            System.out.println("Student not found!");
        } else {
            student.displayStudent();
        }
    }

    // Update student
    public void updateStudent(int id, String name, int age, double marks) {
        Student student = studentMap.get(id);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        if (name == null || name.trim().isEmpty()
                || age <= 0 || marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Invalid student details.");
        }

        student.setName(name);
        student.setAge(age);
        student.setMarks(marks);

        System.out.println("Student updated successfully!");
    }

    // Delete student
    public void deleteStudent(int id) {
        Student student = studentMap.remove(id);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        students.remove(student);
        studentIds.remove(id);

        System.out.println("Student deleted successfully!");
    }

    // Save records to file
    public void saveToFile() {
        File file = new File(FILE_NAME);

        try {
            File parent = file.getParentFile();
            if (parent != null) {
                parent.mkdirs();
            }

            try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
                for (Student student : students) {
                    writer.println(student.getId() + "," +
                            student.getName().replace(",", " ") + "," +
                            student.getAge() + "," +
                            student.getMarks());
                }
            }

            System.out.println("Records saved successfully!");

        } catch (IOException e) {
            System.out.println("File saving error: " + e.getMessage());
        }
    }

    // Load records from file
    public void loadFromFile() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                try {
                    String[] data = line.split(",", 4);

                    if (data.length != 4) {
                        continue;
                    }

                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    int age = Integer.parseInt(data[2]);
                    double marks = Double.parseDouble(data[3]);

                    addStudent(id, name, age, marks);

                } catch (IllegalArgumentException e) {
                    System.out.println("Skipping invalid record: " + line);
                }
            }

        } catch (IOException e) {
            System.out.println("File reading error: " + e.getMessage());
        }
    }
}
