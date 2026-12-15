package com.carpark.error;

import org.springframework.stereotype.Component;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;

import java.util.Optional;
import java.util.function.Function;

@Component
public class ErrorMessageTransformer implements Function<ObjectError, String> {

    @Override
    public String apply(ObjectError error) {
        return Optional.ofNullable(error)
                .map(this::transform)
                .orElse("global: Unknown error");
    }

    private String transform(ObjectError error){
        final String fieldName = (error instanceof FieldError fieldError) ? fieldError.getField() : "global";
        final String errorMessage = error.getDefaultMessage();
        return String.format("%s: %s", fieldName, errorMessage);
    }
}
