package io.github.tofa2021.core.node;

import io.github.tofa2021.core.MenuBuilder;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NodeRouteServiceTest {

    private MenuNode rootWithActionAndSubmenu() {
        return MenuBuilder.menu("Root")
                .action("Action", () -> {
                })
                .submenu("Sub", sub -> sub
                        .action("Leaf", () -> {
                        }))
                .build();
    }

    @Test
    void next_toMenuNode_moves() {
        MenuNode root = rootWithActionAndSubmenu();
        NodeRouteService route = new NodeRouteService(root);

        assertTrue(route.next(1)); // Sub — индекс 1
        assertSame(root.getChild(1), route.getCurrentNode());
    }

    @Test
    void next_toActionNode_returnsFalse() {
        MenuNode root = rootWithActionAndSubmenu();
        NodeRouteService route = new NodeRouteService(root);

        assertFalse(route.next(0)); // Action — индекс 0
        assertSame(root, route.getCurrentNode());
    }

    @Test
    void previous_fromSubmenu_returnsToRoot() {
        MenuNode root = rootWithActionAndSubmenu();
        NodeRouteService route = new NodeRouteService(root);

        route.next(1);
        assertTrue(route.previous());
        assertSame(root, route.getCurrentNode());
    }

    @Test
    void previous_atRoot_returnsFalse() {
        MenuNode root = rootWithActionAndSubmenu();
        NodeRouteService route = new NodeRouteService(root);

        assertFalse(route.canGoPrevious());
        assertFalse(route.previous());
    }

    @Test
    void reset_toAction_throws() {
        MenuNode root = rootWithActionAndSubmenu();
        NodeRouteService route = new NodeRouteService(root);

        ActionNode action = (ActionNode) root.getChild(0);
        assertThrows(IllegalArgumentException.class, () -> route.reset(action));
    }
}
