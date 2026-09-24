package com.carpark.model;

import java.time.LocalDateTime;

public record VehicleParkedResponse(String vehicleReg, int spaceNumber, LocalDateTime timeIn) {
}
