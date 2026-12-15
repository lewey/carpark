package com.carpark.repository;

import com.carpark.model.ParkedVehicle;
import com.carpark.model.ParkingStatus;
import com.carpark.model.Vehicle;
import com.carpark.model.VehicleType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import static org.assertj.core.api.Assertions.assertThat;

public class ParkingSpaceAllocatorTest {

//    private final int carParkingCapacity = 10;
//    private CarParkingAllocator carParkingAllocator;
//    private final ConcurrentHashMap<String, ParkedVehicle> vehicles =
//            new ConcurrentHashMap<>(carParkingCapacity);
//
//    //TODO would this be required
//    @BeforeEach
//    void setUp() {
//        carParkingAllocator = new CarParkingAllocator(carParkingCapacity, vehicles);
//        carParkingAllocator.initialiseQueue();
//    }
//
//    @Test
//    @DisplayName("getStatus should return the correct values when no vehicles are parked")
//    void noVehiclesParked() {
//        assertThat(carParkingAllocator.getParkingStatus())
//                .isEqualTo(new ParkingStatus(10, 0));
//    }
//
//    //TODO could update with add or leave alone
//
//    @Test
//    @DisplayName("getStatus should return the correct values when vehicles are parked")
//    void vehiclesParked() {
//        final String vehicleRegistration = "ABC";
//        final Integer parkingSpaceNumber = 1;
//        final Vehicle vehicle = new Vehicle(vehicleRegistration, VehicleType.SMALL);
//        final ParkedVehicle parkedVehicle = new ParkedVehicle(vehicle, parkingSpaceNumber);
//
//        vehicles.put(vehicleRegistration, parkedVehicle);
//
//        final CarParkingAllocator carParkingRepoWithCar = new CarParkingAllocator(carParkingCapacity, vehicles);
//
//        assertThat(carParkingRepoWithCar.getParkingStatus())
//                .isEqualTo(new ParkingStatus(9, 1));
//    }
//
//    @Test
//    @DisplayName("addVehicle should add a vehicle if a space is available")
//    void addVehicleSpaceAvailable(){
//        final String vehicleRegistration = "ABC";
//        final Vehicle vehicle = new Vehicle(vehicleRegistration, VehicleType.SMALL);
//        final Optional<ParkedVehicle> parkedVehicle = carParkingAllocator.addVehicle(vehicle);
//
//        assertThat(parkedVehicle.isPresent()).isTrue();
//        assertThat(parkedVehicle.get()).isEqualTo(new ParkedVehicle(vehicle, 1));
//        assertThat(vehicles.containsKey(vehicleRegistration)).isTrue();
//    }
}
