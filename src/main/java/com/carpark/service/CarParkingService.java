package com.carpark.service;

import com.carpark.model.*;
import com.carpark.repository.CarParkingAllocator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class CarParkingService {

    private final CarParkingAllocator carParkingAllocator;
    private final TimeManager timeManager;


    public ParkingStatus getParkingStatus() {
        return carParkingAllocator.getParkingStatus();
    }

    public ParkingResult parkVehicle(VehicleParkingRequest vehicleParkingRequest){

        final Vehicle vehicleToPark = new Vehicle(
                new RegistrationNumber(vehicleParkingRequest.vehicleReg()),
                VehicleType.fromCode(vehicleParkingRequest.vehicleType())
        );

        final Instant timeIn = timeManager.getTimeIn();
        return carParkingAllocator.addVehicle(vehicleToPark, timeIn);
    }
}
