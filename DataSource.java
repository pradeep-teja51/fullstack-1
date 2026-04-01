// Experiment 05 - MySQL DataSource (@Primary - default bean)
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("mysqlSource")
@Primary
public class MySQLDataSource implements DataSource {
    @Override
    public String getConnection() {
        return "MySQL connected";
    }
}
