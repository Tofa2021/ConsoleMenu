package io.github.tofa2021.io.error;

import java.util.Map;

public class MapInputErrorMessageSupplier implements InputErrorMessageSupplier {
    private final Map<InputError, String> errors;

    public MapInputErrorMessageSupplier(Map<InputError, String> errors) {
        this.errors = Map.copyOf(errors);
    }

    @Override
    public String getMessage(InputError inputError) {
        return errors.get(inputError);
    }
}
