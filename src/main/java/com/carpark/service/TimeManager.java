package com.carpark.service;

import lombok.RequiredArgsConstructor;

import java.time.Clock;
import java.time.Instant;

@RequiredArgsConstructor
public class TimeManager {
    private final Clock clock;

    public Instant getTimeIn(){
        return clock.instant();
    }
}
