package org.example.io.error;

import java.util.Map;

public class MapInputErrorMessageSupplier implements InputErrorMessageSupplier {
    private final Map<InputError, String> errors;

    public MapInputErrorMessageSupplier(Map<InputError, String> errors) {
        this.errors = errors;
    }

    @Override
    public String getMessage(InputError inputError) {
        return errors.get(inputError);
    }
}
