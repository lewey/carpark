package com.carpark.repository;

import com.carpark.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import static org.assertj.core.api.Assertions.assertThat;

public class VehiclesParkedRegisterTest {

    private final int carParkingCapacity = 10;
    private final ConcurrentHashMap<RegistrationNumber, ParkedVehicle> vehiclesParked =
            new ConcurrentHashMap<>(carParkingCapacity);

    private VehiclesParkedRegister vehiclesParkedRegister;

    private final int vehicleParkingSpace = 1;
    private final RegistrationNumber vehicleRegistration = new RegistrationNumber("ABC123");
    private final Vehicle vehicle = new Vehicle(vehicleRegistration, VehicleType.SMALL);
    private final ParkedVehicle parkedVehicle = new ParkedVehicle(vehicle, vehicleParkingSpace, Instant.now());

    @BeforeEach
    void setUp() {
        vehiclesParkedRegister = new VehiclesParkedRegister(carParkingCapacity, vehiclesParked);
    }

    @Test
    @DisplayName("isVehiclesParked should return false if the vehicle is not parked")
    public void falseNoVehicle(){
        assertThat(vehiclesParkedRegister.isVehicleParked(vehicleRegistration)).isFalse();
    }

    @Test
    @DisplayName("isVehiclesParked should return true if the vehicle is parked")
    public void trueVehiclePresent(){
        vehiclesParked.put(vehicleRegistration, parkedVehicle);
        assertThat(vehiclesParkedRegister.isVehicleParked(vehicleRegistration)).isTrue();
    }

    @Test
    @DisplayName("getParkingStatus should return the correct values when no vehicles are parked")
    void noVehiclesParked() {
        assertThat(vehiclesParkedRegister.getParkingStatus())
                .isEqualTo(new ParkingStatus(10, 0));
    }

    @Test
    @DisplayName("getParkingStatus should return the correct values when vehicles are parked")
    void vehiclesParked() {
        vehiclesParked.put(vehicleRegistration, parkedVehicle);
        assertThat(vehiclesParkedRegister.getParkingStatus())
                .isEqualTo(new ParkingStatus(9, 1));
    }

//    @Test
//    @DisplayName("addVehicle should add a vehicle")
//    void addVehicleSpaceAvailable(){
//
//        Optional<ParkedVehicle> optionalParkedVehicle = vehiclesParkedRegister.addVehicle(parkedVehicle);
//
//        assertThat(parkedVehicle.isPresent()).isTrue();
//        assertThat(parkedVehicle.get()).isEqualTo(new ParkedVehicle(vehicle, 1));
//        assertThat(vehiclesParked.containsKey(vehicleRegistration)).isTrue();
//    }
}
