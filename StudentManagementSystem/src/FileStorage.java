import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class FileStorage implements Storage {
    private final Path file;

    public FileStorage(String fileName) {
        this.file = Path.of(fileName);
    }

    @Override
    public List<Student> load() throws IOException {
        List<Student> students = new ArrayList<>();
        if (!Files.exists(file)) return students;
        for (String line : Files.readAllLines(file)) {
            try {
                students.add(Student.fromFileLine(line));
            } catch (RuntimeException e) {
                System.out.println("Skipped invalid line: " + line);
            }
        }
        return students;
    }

    @Override
    public synchronized void save(Collection<Student> students) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Student s : students) lines.add(s.toFileLine());
        Files.write(file, lines);
    }
}
