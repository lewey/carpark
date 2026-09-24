package com.carpark.controller;

import com.carpark.model.ParkingStatus;
import com.carpark.model.VehicleParkedResponse;
import com.carpark.model.VehicleParkingRequest;
import com.carpark.service.CarParkingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.OK;

//TODO error handling

@RestController
@RequestMapping("/parking")
@RequiredArgsConstructor
public class CarParkingController {

    private final CarParkingService carParkingService;

    @GetMapping()
    @ResponseStatus(OK)
    public ParkingStatus getParkingStatus() {
        return carParkingService.getParkingStatus();
    }

    @PostMapping
    @ResponseStatus(CREATED)
    public VehicleParkedResponse parkVehicle(VehicleParkingRequest vehicleParkingRequest){
        //TODO deal with vehicle already parked

        return carParkingService.parkVehicle(vehicleParkingRequest);
    }

}

