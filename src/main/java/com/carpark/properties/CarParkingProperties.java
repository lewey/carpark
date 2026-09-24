package com.carpark.properties;

import com.carpark.model.VehicleCharge;
import jakarta.validation.constraints.Positive;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

import java.util.Map;

//TODO maybe a cleaner way of doing the charge

@ConfigurationProperties(prefix = "parking")
public record CarParkingProperties(
   @Positive @DefaultValue("100") int capacity,
   Map<Integer, VehicleCharge> vehicleCharge
){}
