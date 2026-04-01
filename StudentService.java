// Experiment 05 - Spring Autowiring with @Primary and @Qualifier
// Student: Pradeep Teja | Roll No: 2400080051

import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;

// DataSource interface
public interface DataSource {
    String getConnection();
}
