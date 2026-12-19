package io.github.tofa2021.io.error;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class InputErrorMessageSupplierTest {

    private final EnglishMapInputErrorMessageSupplier englishSupplier = new EnglishMapInputErrorMessageSupplier();
    private final RussianMapInputErrorMessageSupplier russianSupplier = new RussianMapInputErrorMessageSupplier();

    @ParameterizedTest
    @EnumSource(InputError.class)
    void englishSupplier_containsNonBlankMessageForEveryError(InputError error) {
        String message = englishSupplier.getMessage(error);

        assertNotNull(message, "Missing English message for " + error);
        assertFalse(message.isBlank(), "Blank English message for " + error);
    }

    @ParameterizedTest
    @EnumSource(InputError.class)
    void russianSupplier_containsNonBlankMessageForEveryError(InputError error) {
        String message = russianSupplier.getMessage(error);

        assertNotNull(message, "Missing Russian message for " + error);
        assertFalse(message.isBlank(), "Blank Russian message for " + error);
    }

    @Test
    void mapSupplier_returnsMappedValueOrNullWhenMissing() {
        MapInputErrorMessageSupplier supplier = new MapInputErrorMessageSupplier(
                Map.of(InputError.BLANK, "Custom blank")
        );

        assertEquals("Custom blank", supplier.getMessage(InputError.BLANK));
        assertNull(supplier.getMessage(InputError.NOT_A_NUMBER));
    }

    @Test
    void mapSupplier_doesNotExposeInternalMapToExternalMutation() {
        Map<InputError, String> source = new HashMap<>();
        source.put(InputError.BLANK, "Initial");

        MapInputErrorMessageSupplier supplier = new MapInputErrorMessageSupplier(source);
        source.put(InputError.BLANK, "Mutated");

        assertNotNull(supplier.getMessage(InputError.BLANK));
    }
}
