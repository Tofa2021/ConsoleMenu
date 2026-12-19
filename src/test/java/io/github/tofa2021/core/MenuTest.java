package io.github.tofa2021.core;

import io.github.tofa2021.io.InputService;
import io.github.tofa2021.io.OutputManager;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MenuTest {

    @Mock
    private InputService inputService;

    @Mock
    private OutputManager outputManager;

    @Mock
    private Executable firstAction;

    @Test
    void execute_rendersMenuRunsSelectedActionAndExits() {
        when(firstAction.getTitle()).thenReturn("Create User");
        when(inputService.scanRangeInt(1, 2)).thenReturn(1, 2);

        Menu menu = new Menu(
                inputService,
                outputManager,
                "Main Menu",
                "Select an option:",
                List.of(firstAction),
                "Exit"
        );

        menu.execute();

        verify(firstAction, times(1)).execute();

        InOrder inOrder = inOrder(outputManager);

        inOrder.verify(outputManager).print("Main Menu");
        inOrder.verify(outputManager).print("Select an option:");
        inOrder.verify(outputManager).print("1) Create User");
        inOrder.verify(outputManager).print("2) Exit");

        inOrder.verify(outputManager).print("Main Menu");
        inOrder.verify(outputManager).print("Select an option:");
        inOrder.verify(outputManager).print("1) Create User");
        inOrder.verify(outputManager).print("2) Exit");
        inOrder.verifyNoMoreInteractions();
    }

    @Test
    void execute_supportsNestedMenusWithoutClosingParent() {
        List<String> outputs = new ArrayList<>();
        OutputManager out = outputs::add;

        when(inputService.scanRangeInt(1, 2)).thenReturn(1, 2);
        when(inputService.scanRangeInt(1, 1)).thenReturn(1);

        Menu subMenu = new Menu(inputService, out, "Sub Menu", "Sub header:", List.of(), "Back");
        Menu rootMenu = new Menu(inputService, out, "Root Menu", "Root header:", List.of(subMenu), "Quit");

        rootMenu.execute();

        assertEquals(
                List.of(
                        "Root Menu", "Root header:", "1) Sub Menu", "2) Quit",
                        "Sub Menu", "Sub header:", "1) Back",
                        "Root Menu", "Root header:", "1) Sub Menu", "2) Quit"
                ),
                outputs
        );
    }

    @Test
    void constructor_defensivelyCopiesExecutablesList() {
        when(firstAction.getTitle()).thenReturn("Action");
        when(inputService.scanRangeInt(1, 2)).thenReturn(2);

        List<Executable> mutableList = new ArrayList<>(List.of(firstAction));
        Menu menu = new Menu(inputService, outputManager, "Title", "Header", mutableList, "Exit");

        mutableList.clear();
        menu.execute();

        verify(outputManager).print("1) Action");
        verify(outputManager).print("2) Exit");
    }

    @Test
    void getTitle_returnsMenuTitle() {
        Menu menu = new Menu(inputService, outputManager, "Settings", "Header", List.of(), "Back");

        assertEquals("Settings", menu.getTitle());
    }
}
