package io.github.tofa2021.io;

import io.github.tofa2021.io.error.EnglishMapInputErrorMessageSupplier;
import io.github.tofa2021.io.error.InputError;
import io.github.tofa2021.io.error.InputErrorMessageSupplier;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;

/**
 * High-level input reader with validation loops and configurable error messages.
 */
public class InputService {
    private final InputManager in;
    private final OutputManager out;
    private final InputErrorMessageSupplier errorMessageSupplier;

    public InputService(InputManager in, OutputManager out) {
        this.in = in;
        this.out = out;
        this.errorMessageSupplier = new EnglishMapInputErrorMessageSupplier();
    }

    public InputService() {
        this.in = new SystemInInputManager();
        this.out = new SystemOutOutputManager();
        this.errorMessageSupplier = new EnglishMapInputErrorMessageSupplier();
    }

    public InputService(InputErrorMessageSupplier errorMessageSupplier) {
        this.in = new SystemInInputManager();
        this.out = new SystemOutOutputManager();
        this.errorMessageSupplier = errorMessageSupplier;
    }

    public InputService(InputManager in, OutputManager out, InputErrorMessageSupplier errorMessageSupplier) {
        this.in = in;
        this.out = out;
        this.errorMessageSupplier = errorMessageSupplier;

    }

    private String getErrorMessage(InputError inputError) {
        return errorMessageSupplier.getMessage(inputError);
    }

    public String scan() {
        return in.scan();
    }

    public String scanTrimmedString() {
        return scan().trim();
    }

    public int scanInt(String errorMessage) {
        while (true) {
            try {
                return Integer.parseInt(scanTrimmedString());
            } catch (NumberFormatException e) {
                out.print(errorMessage);
            }
        }
    }

    public int scanInt() {
        return scanInt(getErrorMessage(InputError.NOT_A_NUMBER));
    }

    public long scanLong(String errorMessage) {
        while (true) {
            try {
                return Long.parseLong(scanTrimmedString());
            } catch (NumberFormatException e) {
                out.print(errorMessage);
            }
        }
    }

    public long scanLong() {
        return scanLong(getErrorMessage(InputError.NOT_A_NUMBER));
    }

    public int scanRangeInt(int lower, int upper, String errorMessage) {
        while (true) {
            int input = scanInt();
            if (lower > input || input > upper) {
                out.print(errorMessage);
                continue;
            }
            return input;
        }
    }

    public int scanRangeInt(int lower, int upper) {
        return scanRangeInt(lower, upper, getErrorMessage(InputError.NOT_IN_RANGE));
    }

    public BigDecimal scanBigDecimal(String errorMessage) {
        while (true) {
            try {
                return new BigDecimal(scanTrimmedString());
            } catch (NumberFormatException e) {
                out.print(errorMessage);
            }
        }
    }

    public BigDecimal scanBigDecimal() {
        return scanBigDecimal(getErrorMessage(InputError.NOT_A_NUMBER));
    }

    public BigDecimal scanRangeBigDecimal(BigDecimal lower, BigDecimal upper, String errorMessage) {
        while (true) {
            BigDecimal input = scanBigDecimal();
            if (input.compareTo(lower) < 0 || input.compareTo(upper) > 0) {
                out.print(errorMessage);
                continue;
            }
            return input;
        }
    }

    public BigDecimal scanRangeBigDecimal(BigDecimal lower, BigDecimal upper) {
        return scanRangeBigDecimal(lower, upper, getErrorMessage(InputError.NOT_IN_RANGE));
    }

    public String scanNonBlank(String errorMessage) {
        while (true) {
            String input = scanTrimmedString();
            if (input.isEmpty()) {
                out.print(errorMessage);
                continue;
            }
            return input;
        }
    }

    public String scanNonBlank() {
        return scanNonBlank(getErrorMessage(InputError.BLANK));
    }

    public LocalDateTime scanLocalDateTime(String pattern, String errorMessage) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        while (true) {
            String input = scanTrimmedString();
            try {
                return LocalDateTime.parse(input, formatter);
            } catch (DateTimeParseException e) {
                out.print(errorMessage);
            }
        }
    }

    public LocalDateTime scanLocalDateTime(String pattern) {
        return scanLocalDateTime(pattern, getErrorMessage(InputError.WRONG_DATE_TIME_PATTERN));
    }

    public LocalDate scanLocalDate(String pattern, String errorMessage) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        while (true) {
            String input = scanTrimmedString();
            try {
                return LocalDate.parse(input, formatter);
            } catch (DateTimeParseException e) {
                out.print(errorMessage);
            }
        }
    }

    public LocalDate scanLocalDate(String pattern) {
        return scanLocalDate(pattern, getErrorMessage(InputError.WRONG_DATE_PATTERN));
    }

    /**
     * Prompts the user to select an item from the list using a 1-based index.
     *
     * @param elements non-empty list of items to choose from
     * @return the selected element
     * @throws IllegalStateException if {@code elements} is empty
     */
    public <T> T select(List<T> elements, String errorMessage) {
        if (elements.isEmpty()) {
            throw new IllegalStateException(errorMessage);
        }
        int index = scanRangeInt(1, elements.size()) - 1;
        return elements.get(index);
    }

    public <T> T select(List<T> elements) {
        return select(elements, getErrorMessage(InputError.EMPTY_LIST));
    }

    /**
     * Prompts the user to select an item from the list using a 1-based index.
     *
     * @param elements list of items to choose from
     * @return {@link Optional#empty()} if list is empty and {@link Optional#of(Object)} if list is present
     */
    public <T> Optional<T> selectOrEmpty(List<T> elements) {
        if (elements.isEmpty()) {
            return Optional.empty();
        }
        int index = scanRangeInt(1, elements.size()) - 1;
        return Optional.of(elements.get(index));
    }
}
