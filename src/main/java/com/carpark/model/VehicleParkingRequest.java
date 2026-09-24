package com.carpark.model;

import com.carpark.validation.ValidVehicleType;
import jakarta.validation.constraints.NotBlank;

public record VehicleParkingRequest(
        @NotBlank String vehicleReg,
        @ValidVehicleType Integer vehicleType) {
}
