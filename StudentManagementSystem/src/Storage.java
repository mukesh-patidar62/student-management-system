import java.io.IOException;
import java.util.Collection;
import java.util.List;

public interface Storage {
    List<Student> load() throws IOException;
    void save(Collection<Student> students) throws IOException;
}
