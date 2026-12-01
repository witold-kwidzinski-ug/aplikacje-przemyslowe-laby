package pl.edu.ug.cmms.valid;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = WorkOrderValidator.class)
public @interface ValidWorkOrderPriority {
    String message() default "CRITICAL priority can be only assigned to BREAKDOWN type";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
