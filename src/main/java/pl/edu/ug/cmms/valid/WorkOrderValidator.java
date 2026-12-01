package pl.edu.ug.cmms.valid;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import pl.edu.ug.cmms.workorder.WorkOrder;
import pl.edu.ug.cmms.workorder.WorkOrderRequest;

public class WorkOrderValidator implements ConstraintValidator<ValidWorkOrderPriority, WorkOrderRequest> {

    @Override
    public boolean isValid(WorkOrderRequest wor, ConstraintValidatorContext context) {

        if (wor.priority() == WorkOrder.Priority.CRITICAL && wor.type() != WorkOrder.WorkOrderType.BREAKDOWN) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(context.getDefaultConstraintMessageTemplate())
                    .addPropertyNode("priority")
                    .addConstraintViolation();
            return false;
        }

        return true;

    }
}
