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

    public VehicleParkedResponse parkVehicle(VehicleParkingRequest vehicleParkingRequest){

        //TODO move normalisation to repo
        final Vehicle vehicleToPark = new Vehicle(
                vehicleParkingRequest.vehicleReg(),
                VehicleType.fromCode(vehicleParkingRequest.vehicleType()));

        final Instant timeIn = timeManager.getTimeIn();

        carParkingAllocator.addVehicle(vehicleToPark, timeIn)
                    .map(this::createResponse)
                    .orElseThrow(() -> new IllegalArgumentException("")); //TODO domain exception though it is not clear what it would be here
        return null;

    }

    private VehicleParkedResponse createResponse(ParkedVehicle parkedVehicle){
        return new VehicleParkedResponse(parkedVehicle.vehicle().) //TODO reg
    }
}
