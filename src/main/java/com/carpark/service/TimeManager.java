package com.carpark.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.Clock;
import java.time.Instant;

@Component
@RequiredArgsConstructor
public class TimeManager {
    private final Clock clock;

    public Instant getTimeIn(){
        return clock.instant();
    }
}
