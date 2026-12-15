package com.carpark.model;

import java.time.Instant;

public record VehicleParkedResponse(String vehicleReg, int spaceNumber, Instant timeIn) {
}
