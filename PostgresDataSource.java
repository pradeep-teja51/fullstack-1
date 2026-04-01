// Experiment 05 - StudentService using @Autowired, @Qualifier, @Primary
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    private DataSource defaultSource;  // gets mysqlSource via @Primary

    @Autowired
    @Qualifier("postgresSource")
    private DataSource postgresSource; // explicitly selected

    public void printConnections() {
        System.out.println("Default (via @Primary)    : " + defaultSource.getConnection());
        System.out.println("Explicit (via @Qualifier) : " + postgresSource.getConnection());
    }

    public void fetchStudents() {
        System.out.println("Fetched 5 students from database.");
    }
}
