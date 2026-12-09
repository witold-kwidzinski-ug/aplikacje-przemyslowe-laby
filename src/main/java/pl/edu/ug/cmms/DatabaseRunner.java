package pl.edu.ug.cmms;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Component;

@Component
public class DatabaseRunner implements ApplicationRunner {

    private final JdbcClient jdbcClient;

    public DatabaseRunner(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @Override
    public void run(ApplicationArguments args) {
        long mCount = jdbcClient.sql("SELECT COUNT(*) FROM machines").query(Long.class).single();
        System.out.println("Ilosc maszyn z bazy: " + mCount);

        long woCount = jdbcClient.sql("SELECT COUNT(*) FROM work_orders").query(Long.class).single();
        System.out.println("Ilosc zlecen z bazy: " + woCount);
    }

}
