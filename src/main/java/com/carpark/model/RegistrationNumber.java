package com.carpark.model;

import java.util.Locale;

public record RegistrationNumber(String registration) {
        public RegistrationNumber {
            registration = registration.toUpperCase(Locale.ROOT).trim();
        }
}
