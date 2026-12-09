package pl.edu.ug.cmms;

import jakarta.annotation.PostConstruct;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Component;
import pl.edu.ug.cmms.machine.ImportedMachineInfo;
import pl.edu.ug.cmms.machine.Machine;
import pl.edu.ug.cmms.workorder.WorkOrder;

import java.util.List;

@Component
public class DatabaseLoader {
    private final JdbcClient jdbcClient;
    private final List<Machine> machines;
    private final List<WorkOrder> workOrders;

    public DatabaseLoader(JdbcClient jdbcClient, ImportedMachineInfo importedMachineInfo, List<WorkOrder> workOrders) {
        this.jdbcClient = jdbcClient;
        this.machines = importedMachineInfo.machines();
        this.workOrders = workOrders;
    }

    @PostConstruct
    public void load() {
        long machineCount = this.jdbcClient.sql("SELECT COUNT(*) FROM machines").query(Long.class).single();

        if (machineCount == 0) {
            for (Machine m: this.machines) {
                this.jdbcClient.sql("INSERT INTO machines (id, name, type, hall, created_at) VALUES (?, ?, ?, ?, ?)")
                        .params(Integer.parseInt(m.id().split("-")[1]),
                                m.name(),
                                m.type().name(),
                                m.hall(),
                                m.createdAt()).update();
            }
        }

        long woCount = this.jdbcClient.sql("SELECT COUNT(*) FROM work_orders").query(Long.class).single();

        if (woCount == 0) {
            for (WorkOrder wo: this.workOrders) {
                this.jdbcClient.sql("INSERT INTO work_orders (id, machine_id, type, priority, status, reported_at, closed_at) VALUES (?, ?, ?, ?, ?, ?, ?)")
                        .params(Integer.parseInt(wo.id().split("-")[1]),
                                Integer.parseInt(wo.machineId().split("-")[1]),
                                wo.type().name(),
                                wo.priority().name(),
                                wo.status().name(),
                                wo.reportedAt(),
                                wo.closedAt()).update();
            }
        }

    }

}
