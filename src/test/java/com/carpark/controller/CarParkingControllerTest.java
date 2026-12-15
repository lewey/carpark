package com.carpark.controller;

import com.carpark.error.ErrorMessageTransformer;
import com.carpark.model.ParkingStatus;
import com.carpark.service.CarParkingService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/*
    @WebMvcTest only caters for the controller layer so an import is required for this @SpringBootTest would but that
    requires a full container.
 */

@WebMvcTest(CarParkingController.class)
@Import(ErrorMessageTransformer.class)
public class CarParkingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CarParkingService carParkingService;

    @DisplayName("Should return a status of OK with the correct car park status")
    @Test
    void  testParkingStatus() throws Exception {
        final int availableSpaces = 10;
        final int occupiedSpaces = 1;

        when(carParkingService.getParkingStatus()).thenReturn(new ParkingStatus(availableSpaces, occupiedSpaces));

        mockMvc.perform(get("/parking")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.occupiedSpaces").value(occupiedSpaces))
                .andExpect(jsonPath("$.availableSpaces").value(availableSpaces));

    }

    @DisplayName("Should return a status of OK with the correct car park status")
    @Test
    void  testParkingVehicle() throws Exception {
        final int availableSpaces = 10;
        final int occupiedSpaces = 1;

        when(carParkingService.getParkingStatus()).thenReturn(new ParkingStatus(availableSpaces, occupiedSpaces));

        mockMvc.perform(post("/parking")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.occupiedSpaces").value(occupiedSpaces))
                .andExpect(jsonPath("$.availableSpaces").value(availableSpaces));

    }
}
