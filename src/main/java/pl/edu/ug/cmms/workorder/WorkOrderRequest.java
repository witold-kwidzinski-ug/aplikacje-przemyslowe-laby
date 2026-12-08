package pl.edu.ug.cmms.workorder;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import pl.edu.ug.cmms.valid.ValidWorkOrderPriority;

@ValidWorkOrderPriority
public record WorkOrderRequest(@NotBlank String machineId, @NotNull WorkOrder.WorkOrderType type, @NotNull WorkOrder.Priority priority) {
}
