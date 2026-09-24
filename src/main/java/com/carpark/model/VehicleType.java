package com.carpark.model;

import java.util.Arrays;

public enum VehicleType {
    SMALL(1),
    MEDIUM(2),
    LARGE(3);

    private final int code;

    VehicleType(int code) {
        this.code = code;
    }

    //TODO update exception or make it safer or look to do sealed interface due to static nature. Is it thread safe?
    public static VehicleType fromCode(int code){
        return Arrays.stream(values())
                .filter(x -> x.code == code)
                .findFirst()
                .orElseThrow( () -> new IllegalArgumentException(""));
    }
}
