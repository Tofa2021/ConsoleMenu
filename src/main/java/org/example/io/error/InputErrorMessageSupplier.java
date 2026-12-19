package org.example.io.error;

@FunctionalInterface
public interface InputErrorMessageSupplier {
    String getMessage(InputError inputError);
}
