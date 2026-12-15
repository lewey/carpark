package com.carpark.config;

import com.carpark.properties.CarParkingProperties;
import com.carpark.repository.CarParkingAllocator;
import com.carpark.repository.ParkingSpaceAllocator;
import com.carpark.repository.VehiclesParkedRegister;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;
import java.util.concurrent.ConcurrentHashMap;


@Configuration
public class CarParkingConfig {

    @Bean
    public VehiclesParkedRegister vehiclesParkedRegister(CarParkingProperties properties){
        return new VehiclesParkedRegister(properties.capacity(), new ConcurrentHashMap<>(properties.capacity()));
    }

    @Bean
    public ParkingSpaceAllocator parkingSpaceAllocator(CarParkingProperties properties){
        return new ParkingSpaceAllocator(properties.capacity());
    }

    @Bean
    public Clock clock() {
        return Clock.systemDefaultZone();
    }
}