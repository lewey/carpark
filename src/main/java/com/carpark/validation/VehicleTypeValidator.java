package com.carpark.validation;

import com.carpark.properties.CarParkingProperties;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class VehicleTypeValidator implements ConstraintValidator<ValidVehicleType, Integer> {

    private final CarParkingProperties parkingProperties;

    @Override
    public boolean isValid(@NotNull Integer value, ConstraintValidatorContext context) {
        return parkingProperties.vehicleCharge().containsKey(value);
    }
}