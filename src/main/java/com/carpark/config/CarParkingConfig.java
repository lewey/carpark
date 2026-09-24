package com.carpark.config;

import com.carpark.properties.CarParkingProperties;
import com.carpark.repository.CarParkingAllocator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.ConcurrentHashMap;


@Configuration
public class CarParkingConfig {

    @Bean
    public CarParkingAllocator carParkingRepository(CarParkingProperties properties){
        return new CarParkingAllocator(
                properties.capacity(),
                new ConcurrentHashMap<>(properties.capacity())
        );
    }
}