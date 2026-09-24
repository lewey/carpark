package com.carpark.model;

public sealed interface ParkingResult permits ParkingFailure, ParkingSuccess {}
