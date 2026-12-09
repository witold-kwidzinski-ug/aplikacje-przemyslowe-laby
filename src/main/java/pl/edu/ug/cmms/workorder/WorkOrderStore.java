package pl.edu.ug.cmms.workorder;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
public class WorkOrderStore {
    private final JdbcClient jdbcClient;

    public WorkOrderStore(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    private static WorkOrder workOrderConverted(ResultSet rs, int row) throws SQLException {
        return new WorkOrder(String.format("WO-%04d", rs.getInt("id")),
                String.format("M-%02d", rs.getInt("machine_id")),
                WorkOrder.WorkOrderType.valueOf(rs.getString("type")),
                WorkOrder.Priority.valueOf(rs.getString("priority")),
                WorkOrder.WorkOrderStatus.valueOf(rs.getString("status")),
                rs.getObject("reported_at", LocalDateTime.class),
                rs.getObject("closed_at", LocalDateTime.class)
                );
    }

    public List<WorkOrder> getAll(Optional<WorkOrder.WorkOrderStatus> s) {
        if (s.isPresent()) {
            return jdbcClient.sql("SELECT * FROM work_orders WHERE status=? ORDER BY id").param(s.get().name()).query(WorkOrderStore::workOrderConverted).list();
        }
        return jdbcClient.sql("SELECT * FROM work_orders ORDER BY id").query(WorkOrderStore::workOrderConverted).list();
    }

}
