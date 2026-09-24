package com.carpark.repository;

import com.carpark.exceptions.DuplicateVehicleException;
import com.carpark.model.*;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.Optional;
import java.util.PriorityQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.IntStream;

@Repository
@RequiredArgsConstructor
public class CarParkingAllocator {

    private final int parkingSpaceCapacity;
    private final ConcurrentHashMap<String, ParkedVehicle> vehiclesParked;
    private final PriorityQueue<Integer> spaces = new PriorityQueue<>();
    private final ReentrantLock lock = new ReentrantLock();

    @PostConstruct
    public void initialiseQueue() {
        IntStream.rangeClosed(1, parkingSpaceCapacity).forEach(spaces::add);
    }

    public ParkingStatus getParkingStatus(){
        final int noOfCarsParked = vehiclesParked.size();
        return new ParkingStatus(parkingSpaceCapacity - noOfCarsParked, noOfCarsParked);
    }

    public ParkingResult addVehicle(Vehicle vehicle, Instant timeIn){
        lock.lock();
        try{
            if(canBeParked(vehicle)){
                return new ParkingSuccess(parkVehicle(vehicle, timeIn));
            }else{
                return new ParkingFailure("CAR PARK FULL");
            }
        } finally {
            lock.unlock();
        }
    }

    public Optional<ParkedVehicle> removeVehicle(Vehicle vehicle){
        lock.lock();
        try{
            return Optional.ofNullable(vehiclesParked.remove(vehicle.getNormalizedRegistration()))
                    .map(unparkedVehicle -> {
                        reassignSpace(unparkedVehicle.parkingSpace());
                        return unparkedVehicle;
                    });
        }finally {
            lock.unlock();
        }
    }

    private boolean canBeParked(Vehicle vehicle){
        if(vehiclesParked.containsKey(vehicle.getNormalizedRegistration())){
            throw new DuplicateVehicleException();
        }

        return spaces.peek() != null;
    }

    private ParkedVehicle parkVehicle(Vehicle vehicle, Instant timeIn){
        final ParkedVehicle parkedVehicle = new ParkedVehicle(vehicle, spaces.poll(), timeIn);
        vehiclesParked.put(vehicle.getNormalizedRegistration(), parkedVehicle);
        return parkedVehicle;
    }

    private void reassignSpace(int space){ spaces.add(space);}
}
