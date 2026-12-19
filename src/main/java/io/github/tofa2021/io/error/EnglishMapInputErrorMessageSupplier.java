package io.github.tofa2021.io.error;

import java.util.Map;

public final class EnglishMapInputErrorMessageSupplier extends MapInputErrorMessageSupplier {
    public EnglishMapInputErrorMessageSupplier() {
        super(Map.of(
                InputError.BLANK, "Input must not be blank",
                InputError.WRONG_DATE_TIME_PATTERN, "Wrong date time pattern",
                InputError.WRONG_DATE_PATTERN, "Wrong date pattern",
                InputError.EMPTY_LIST, "List is empty",
                InputError.NOT_A_NUMBER, "Input must be a valid number",
                InputError.NOT_IN_RANGE, "Input must be in range"
        ));
    }
}
