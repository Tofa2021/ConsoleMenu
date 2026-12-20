package io.github.tofa2021.core;

import io.github.tofa2021.core.node.MenuNode;
import io.github.tofa2021.core.node.Node;
import io.github.tofa2021.core.node.NodeRouteService;
import io.github.tofa2021.core.render.MenuLayout;
import io.github.tofa2021.core.render.RenderService;
import io.github.tofa2021.io.InputService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MenuControllerTest {

    private final MenuLayout layout = new MenuLayout();

    @Mock
    private InputService inputService;

    @Mock
    private RenderService renderService;

    @Test
    void run_executesActionNodeAndExits() {
        Executable action = mock(Executable.class);
        MenuNode root = MenuBuilder.menu("Root")
                .action("Do", action)
                .build();

        NodeRouteService route = new NodeRouteService(root);
        MenuController controller = new MenuController(
                inputService, route, renderService, layout);

        when(inputService.scanRangeInt(1, 2)).thenReturn(1, 2);

        controller.run();

        verify(action, times(1)).execute();
        verify(renderService, times(2)).render(any(Node.class), eq(false));
        verifyNoMoreInteractions(renderService);
    }

    @Test
    void run_navigatesIntoSubmenuAndBackToParent() {
        Executable leafAction = mock(Executable.class);
        MenuNode submenu = MenuBuilder.menu("Sub")
                .action("Leaf", leafAction)
                .build();
        MenuNode root = MenuBuilder.menu("Root")
                .submenu("Sub", sub -> sub.action("Leaf", leafAction))
                .action("Other", mock(Executable.class))
                .build();

        NodeRouteService route = new NodeRouteService(root);
        MenuController controller = new MenuController(
                inputService, route, renderService, layout);

        when(inputService.scanRangeInt(1, 3)).thenReturn(1, 2, 3);

        controller.run();

        verify(leafAction, never()).execute();
        verify(renderService, times(3)).render(any(Node.class), anyBoolean());
    }

    @Test
    void run_whenActionThrows_propagates() {
        Executable action = mock(Executable.class);
        doThrow(new RuntimeException("boom")).when(action).execute();
        MenuNode root = MenuBuilder.menu("Root")
                .action("Do", action)
                .build();

        NodeRouteService route = new NodeRouteService(root);
        MenuController controller = new MenuController(
                inputService, route, renderService, layout);

        when(inputService.scanRangeInt(1, 2)).thenReturn(1);

        assertThrows(RuntimeException.class, controller::run);
        verify(action).execute();
    }

    @Test
    void run_isReusableAfterExit() {
        Executable action = mock(Executable.class);
        MenuNode root = MenuBuilder.menu("Root")
                .action("Do", action)
                .build();
        NodeRouteService route = new NodeRouteService(root);
        MenuController controller = new MenuController(
                inputService, route, renderService, layout);

        when(inputService.scanRangeInt(1, 2)).thenReturn(1, 2);
        controller.run();

        when(inputService.scanRangeInt(1, 2)).thenReturn(2);
        controller.run();

        verify(action, times(1)).execute();
    }
}
