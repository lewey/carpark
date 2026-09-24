package com.carpark.model;

import java.time.Instant;

public record ParkedVehicle(Vehicle vehicle, Integer parkingSpace, Instant timeIn) { }
