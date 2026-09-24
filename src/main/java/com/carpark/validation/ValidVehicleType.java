package com.carpark.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = VehicleTypeValidator.class)
@Documented
public @interface ValidVehicleType {
    String message() default "Invalid vehicle type provided.";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] overrides() default {};
}
