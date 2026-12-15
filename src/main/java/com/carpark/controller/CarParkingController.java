package com.carpark.controller;

import com.carpark.model.*;
import com.carpark.service.CarParkingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.OK;

@RestController
@RequestMapping("/parking")
@RequiredArgsConstructor
public class CarParkingController{

    private final CarParkingService carParkingService;

    @GetMapping()
    @ResponseStatus(OK)
    public ParkingStatus getParkingStatus() {
        return carParkingService.getParkingStatus();
    }

    @PostMapping
    public ResponseEntity<?> parkVehicle(@Valid @RequestBody VehicleParkingRequest vehicleParkingRequest){

        final ParkingResult parkingResult = carParkingService.parkVehicle(vehicleParkingRequest);
        return switch (parkingResult) {
            case ParkingSuccess(ParkedVehicle(var vehicle, var space, var timeIn)) ->
                    ResponseEntity.status(HttpStatus.CREATED).body(new VehicleParkedResponse(vehicle.registrationNumber().registration(), space, timeIn));

            case ParkingFull ignored ->
                    ResponseEntity.status(HttpStatus.CONFLICT).body(new ErrorResponse("CAR PARK FULL"));
        };
    }
}

