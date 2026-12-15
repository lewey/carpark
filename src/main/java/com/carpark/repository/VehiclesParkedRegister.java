package com.carpark.repository;

import com.carpark.model.ParkedVehicle;
import com.carpark.model.ParkingStatus;
import com.carpark.model.RegistrationNumber;
import lombok.RequiredArgsConstructor;

import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@RequiredArgsConstructor
public class VehiclesParkedRegister {

    private final int parkingSpaceCapacity;
    private final ConcurrentHashMap<RegistrationNumber, ParkedVehicle> vehiclesParked;

    public boolean isVehicleParked(RegistrationNumber registrationNumber) {
        return vehiclesParked.containsKey(registrationNumber);
    }

    public Optional<ParkedVehicle> addVehicle(ParkedVehicle parkedVehicle){
        return Optional.ofNullable(vehiclesParked.put(parkedVehicle.vehicle().registrationNumber(), parkedVehicle));
    }

    public Optional<ParkedVehicle> removeVehicle(RegistrationNumber registrationNumber){
        return Optional.ofNullable(vehiclesParked.remove(registrationNumber));
    }

    public ParkingStatus getParkingStatus(){
        final int numberOfVehiclesParked = vehiclesParked.size();
        return new ParkingStatus(parkingSpaceCapacity - numberOfVehiclesParked, numberOfVehiclesParked);
    }
}
