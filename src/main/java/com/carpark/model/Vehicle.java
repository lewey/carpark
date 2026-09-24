package com.carpark.model;

//TODO perhaps Vehicle should normalize the reg
public record Vehicle(String registration, VehicleType vehicleType) {
    public String getNormalizedRegistration(){
        return registration.toLowerCase().trim();
    }
}
