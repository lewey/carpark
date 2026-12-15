package com.carpark.repository;

import com.carpark.exceptions.DuplicateVehicleException;
import com.carpark.model.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import java.time.Instant;
import java.util.Optional;
import java.util.concurrent.locks.ReentrantLock;

@Repository
@RequiredArgsConstructor
public class CarParkingAllocator {

    private final VehiclesParkedRegister vehiclesParkedRegister;
    private final ParkingSpaceAllocator parkingSpaceAllocator;

    private final ReentrantLock lock = new ReentrantLock();
    public ParkingStatus getParkingStatus(){ return vehiclesParkedRegister.getParkingStatus(); }

    public ParkingResult addVehicle(Vehicle vehicle, Instant timeIn) {
        lock.lock();
        try {
            if (canBeParked(vehicle)) {
                return new ParkingSuccess(parkVehicle(vehicle, timeIn));
            } else {
                return new ParkingFull();
            }
        } finally {
            lock.unlock();
        }
    }

    public Optional<ParkedVehicle> removeVehicle(Vehicle vehicle){
        lock.lock();
        try{
            return  vehiclesParkedRegister.removeVehicle(vehicle.registrationNumber())
                    .map(unparkedVehicle -> {
                        parkingSpaceAllocator.reassignSpace(unparkedVehicle.parkingSpace());
                        return unparkedVehicle;
                    });
        }finally {
            lock.unlock();
        }
    }

    private boolean canBeParked(Vehicle vehicle){
        if(vehiclesParkedRegister.isVehicleParked(vehicle.registrationNumber())){
            throw new DuplicateVehicleException();
        }

        return parkingSpaceAllocator.isSpaceAvailable();
    }

    private ParkedVehicle parkVehicle(Vehicle vehicle, Instant timeIn){
        final ParkedVehicle parkedVehicle = new ParkedVehicle(vehicle, parkingSpaceAllocator.allocateSpace(), timeIn);
        vehiclesParkedRegister.addVehicle(parkedVehicle);
        return parkedVehicle;
    }
}
