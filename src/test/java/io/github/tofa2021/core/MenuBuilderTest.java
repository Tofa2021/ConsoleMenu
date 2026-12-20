package io.github.tofa2021.core;

import io.github.tofa2021.core.node.ActionNode;
import io.github.tofa2021.core.node.MenuNode;
import io.github.tofa2021.core.node.Node;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MenuBuilderTest {

    @Test
    void build_createsMenuNodeWithChildren() {
        MenuNode root = MenuBuilder.menu("Root")
                .action("A", () -> {
                })
                .action("B", () -> {
                })
                .build();

        assertEquals("Root", root.getData().title());
        assertEquals(2, root.getChildren().size());
        assertFalse(root.isAction());
        assertTrue(root.isRoot());
    }

    @Test
    void build_setsParentOnChildren() {
        MenuNode root = MenuBuilder.menu("Root")
                .action("A", () -> {
                })
                .build();

        Node child = root.getChild(0);
        assertSame(root, child.getParent());
        assertFalse(child.isRoot());
    }

    @Test
    void build_nestedSubmenu_setsParentsAtAllLevels() {
        MenuNode root = MenuBuilder.menu("Root")
                .submenu("Sub", sub -> sub
                        .action("Leaf", () -> {
                        }))
                .build();

        Node sub = root.getChild(0);
        Node leaf = sub.getChild(0);

        assertSame(root, sub.getParent());
        assertSame(sub, leaf.getParent());
        assertTrue(leaf.isLeaf());
    }

    @Test
    void build_whenEmpty_throws() {
        MenuBuilder builder = MenuBuilder.menu("Empty");
        assertThrows(IllegalStateException.class, builder::build);
    }

    @Test
    void build_whenSubmenuEmpty_throws() {
        assertThrows(IllegalStateException.class, () ->
                MenuBuilder.menu("Root")
                        .submenu("Empty", sub -> {
                        })
                        .build());
    }

    @Test
    void build_preservesOrder() {
        MenuNode root = MenuBuilder.menu("Root")
                .action("First", () -> {
                })
                .action("Second", () -> {
                })
                .action("Third", () -> {
                })
                .build();

        List<String> titles = root.getChildren().stream()
                .map(n -> n.getData().title())
                .toList();

        assertEquals(List.of("First", "Second", "Third"), titles);
    }

    @Test
    void actionNode_executesDelegate() {
        Executable action = () -> {
        };
        MenuNode root = MenuBuilder.menu("Root")
                .action("A", action)
                .build();

        ActionNode node = (ActionNode) root.getChild(0);
        assertDoesNotThrow(node::execute);
    }

    @Test
    void build_twice_throwsOnSecondCall() {
        MenuBuilder builder = MenuBuilder.menu("Root")
                .action("A", () -> {
                });
        MenuNode first = builder.build();
        assertNotNull(first);
        assertThrows(IllegalStateException.class, builder::build);
    }

    @Test
    void addChild_whenChildAlreadyHasParent_throws() {
        MenuNode parent1 = MenuBuilder.menu("P1")
                .action("A", () -> {
                })
                .build();
        MenuNode parent2 = MenuBuilder.menu("P2")
                .action("B", () -> {
                })
                .build();

        Node child = parent1.getChild(0);
        assertThrows(IllegalStateException.class, () -> parent2.addChild(child));
    }

    @Test
    void addChild_whenSelf_throws() {
        MenuNode root = MenuBuilder.menu("Root")
                .action("A", () -> {
                })
                .build();

        assertThrows(IllegalArgumentException.class, () -> root.addChild(root));
    }
}
