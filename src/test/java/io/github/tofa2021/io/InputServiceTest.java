package io.github.tofa2021.io;

import io.github.tofa2021.io.error.InputError;
import io.github.tofa2021.io.error.InputErrorMessageSupplier;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InputServiceTest {

    @Mock
    private InputManager in;

    @Mock
    private OutputManager out;

    private InputService inputService;

    @BeforeEach
    void setUp() {
        inputService = new InputService(in, out);
    }

    @Test
    void scanTrimmedString_trimsSpaces() {
        when(in.scan()).thenReturn("   hello world   ");

        assertEquals("hello world", inputService.scanTrimmedString());
    }

    @Test
    void scanInt_retriesOnInvalidInputAndPrintsCustomError() {
        when(in.scan()).thenReturn("abc", "  ", "42");

        int result = inputService.scanInt("Custom int error");

        assertEquals(42, result);
        verify(out, times(2)).print("Custom int error");
    }

    @Test
    void scanInt_usesDefaultErrorSupplier() {
        InputErrorMessageSupplier supplier = mock(InputErrorMessageSupplier.class);
        when(supplier.getMessage(InputError.NOT_A_NUMBER)).thenReturn("ERR_NUM");
        InputService customService = new InputService(in, out, supplier);

        when(in.scan()).thenReturn("nan", "-10");

        assertEquals(-10, customService.scanInt());
        verify(out).print("ERR_NUM");
    }

    @Test
    void scanLong_parsesValidAndRetriesOnInvalid() {
        when(in.scan()).thenReturn("wrong", "999999999999");

        long result = inputService.scanLong("Bad long");

        assertEquals(999999999999L, result);
        verify(out).print("Bad long");
    }

    @Test
    void scanRangeInt_acceptsBoundariesAndRejectsOutOfRange() {
        when(in.scan()).thenReturn("0", "6", "1");
        assertEquals(1, inputService.scanRangeInt(1, 5, "Out of range"));
        verify(out, times(2)).print("Out of range");

        when(in.scan()).thenReturn("5");
        assertEquals(5, inputService.scanRangeInt(1, 5, "Out of range"));
    }

    @Test
    void scanBigDecimal_parsesDecimalAndRetriesOnInvalid() {
        when(in.scan()).thenReturn("not-decimal", "  123.45  ");

        BigDecimal result = inputService.scanBigDecimal("Bad decimal");

        assertEquals(new BigDecimal("123.45"), result);
        verify(out).print("Bad decimal");
    }

    @Test
    void scanRangeBigDecimal_validatesRangeInclusive() {
        BigDecimal min = new BigDecimal("10.0");
        BigDecimal max = new BigDecimal("20.0");
        when(in.scan()).thenReturn("9.99", "20.01", "15.5");

        BigDecimal result = inputService.scanRangeBigDecimal(min, max, "Decimal out of range");

        assertEquals(new BigDecimal("15.5"), result);
        verify(out, times(2)).print("Decimal out of range");
    }

    @Test
    void scanNonBlank_rejectsBlankAndReturnsTrimmed() {
        when(in.scan()).thenReturn("", "   ", "  valid text  ");

        String result = inputService.scanNonBlank("Cannot be blank");

        assertEquals("valid text", result);
        verify(out, times(2)).print("Cannot be blank");
    }

    @Test
    void scanLocalDate_parsesValidDateAndRetriesOnWrongPattern() {
        when(in.scan()).thenReturn("2026/12/20", "20.12.2026");

        LocalDate result = inputService.scanLocalDate("dd.MM.yyyy", "Wrong date");

        assertEquals(LocalDate.of(2026, 12, 20), result);
        verify(out).print("Wrong date");
    }

    @Test
    void scanLocalDateTime_parsesValidDateTimeAndRetriesOnWrongPattern() {
        when(in.scan()).thenReturn("invalid", "20.12.2026 14:30");

        LocalDateTime result = inputService.scanLocalDateTime("dd.MM.yyyy HH:mm", "Wrong datetime");

        assertEquals(LocalDateTime.of(2026, 12, 20, 14, 30), result);
        verify(out).print("Wrong datetime");
    }

    @Test
    void select_returnsElementByOneBasedIndex() {
        List<String> options = List.of("First", "Second", "Third");
        when(in.scan()).thenReturn("2");

        String selected = inputService.select(options, "Empty");

        assertEquals("Second", selected);
        verifyNoInteractions(out);
    }

    @Test
    void select_whenListIsEmpty_throwsIllegalStateException() {
        IllegalStateException ex = assertThrows(
                IllegalStateException.class,
                () -> inputService.select(List.of(), "List cannot be empty")
        );

        assertEquals("List cannot be empty", ex.getMessage());
        verifyNoInteractions(in, out);
    }

    @Test
    void selectOrEmpty_whenEmpty_returnsEmptyOptionalWithoutScanning() {
        Optional<String> result = inputService.selectOrEmpty(List.of());

        assertTrue(result.isEmpty());
        verifyNoInteractions(in, out);
    }

    @Test
    void selectOrEmpty_whenNotEmpty_returnsSelectedElement() {
        when(in.scan()).thenReturn("1");

        Optional<String> result = inputService.selectOrEmpty(List.of("OnlyItem"));

        assertEquals(Optional.of("OnlyItem"), result);
    }
}
