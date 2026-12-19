package io.github.tofa2021.io.error;

@FunctionalInterface
public interface InputErrorMessageSupplier {
    String getMessage(InputError inputError);
}
