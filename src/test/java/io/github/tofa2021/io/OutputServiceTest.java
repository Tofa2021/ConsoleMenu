package io.github.tofa2021.io;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OutputServiceTest {

    @Mock
    private OutputManager out;

    private OutputService outputService;

    @BeforeEach
    void setUp() {
        outputService = new OutputService(out);
    }

    @Test
    void printNumericList_printsNumberedItemsStartingFromOne() {
        List<String> items = List.of("Apple", "Banana", "Cherry");

        outputService.printNumericList(items, String::toUpperCase);

        InOrder inOrder = inOrder(out);
        inOrder.verify(out).print("1) APPLE");
        inOrder.verify(out).print("2) BANANA");
        inOrder.verify(out).print("3) CHERRY");
        verifyNoMoreInteractions(out);
    }

    @Test
    void printList_printsMappedElements() {
        Set<Integer> items = Set.of(10);

        outputService.printList(items, n -> "Item #" + n);

        verify(out).print("Item #10");
        verifyNoMoreInteractions(out);
    }

    @Test
    void printNumericListOrEmpty_whenEmpty_printsMessageAndReturnsFalse() {
        boolean result = outputService.printNumericListOrEmpty(List.of(), Object::toString, "Nothing found");

        assertFalse(result);
        verify(out).print("Nothing found");
        verifyNoMoreInteractions(out);
    }

    @Test
    void printNumericListOrEmpty_whenNotEmpty_printsItemsAndReturnsTrue() {
        boolean result = outputService.printNumericListOrEmpty(List.of("First"), s -> s, "Nothing found");

        assertTrue(result);
        verify(out).print("1) First");
        verify(out, never()).print("Nothing found");
    }

    @Test
    void printListOrEmpty_whenEmpty_printsMessageAndReturnsFalse() {
        boolean result = outputService.printListOrEmpty(List.of(), Object::toString, "Empty list");

        assertFalse(result);
        verify(out).print("Empty list");
        verifyNoMoreInteractions(out);
    }

    @Test
    void printListOrEmpty_whenNotEmpty_printsItemsAndReturnsTrue() {
        boolean result = outputService.printListOrEmpty(List.of("A", "B"), s -> s, "Empty list");

        assertTrue(result);
        InOrder inOrder = inOrder(out);
        inOrder.verify(out).print("A");
        inOrder.verify(out).print("B");
        verifyNoMoreInteractions(out);
    }
}
