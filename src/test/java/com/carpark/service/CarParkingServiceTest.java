package com.carpark.service;

import com.carpark.model.ParkingStatus;
import com.carpark.repository.CarParkingAllocator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static org.assertj.core.api.Assertions.assertThat;

public class CarParkingServiceTest {

    private final CarParkingAllocator carParkingAllocator = Mockito.mock(CarParkingAllocator.class);
    private CarParkingService carParkingService;

    @BeforeEach
    void setUp() {
        carParkingService = new CarParkingService(carParkingAllocator, null);
    }

    @Test
    @DisplayName("getParkingStaus should return a ParkingStatus result")
    void getParkingStatus(){
        Mockito.when(carParkingAllocator.getParkingStatus()).thenReturn(new ParkingStatus(10, 0));
        assertThat(carParkingService.getParkingStatus()).isEqualTo(new ParkingStatus(10, 0));
    }
}
