package io.github.tofa2021.core.render;

import io.github.tofa2021.core.MenuBuilder;
import io.github.tofa2021.core.node.MenuNode;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MenuLayoutTest {

    private final MenuLayout layout = new MenuLayout();

    private MenuNode rootWith(int childCount) {
        MenuBuilder b = MenuBuilder.menu("Root");
        for (int i = 0; i < childCount; i++) {
            b.action("A" + i, () -> {
            });
        }
        return b.build();
    }

    @Test
    void optionCount_withoutBack_isChildrenPlusExit() {
        assertEquals(3, layout.optionCount(rootWith(2), false));
    }

    @Test
    void optionCount_withBack_isChildrenPlusBackPlusExit() {
        assertEquals(3, layout.optionCount(rootWith(1), true));
    }

    @Test
    void backOptionIndex_withoutBack_isMinusOne() {
        assertEquals(-1, layout.backOptionIndex(rootWith(1), false));
    }

    @Test
    void backOptionIndex_withBack_isChildrenPlusOne() {
        assertEquals(3, layout.backOptionIndex(rootWith(2), true));
    }

    @Test
    void exitOptionIndex_withoutBack_isChildrenPlusOne() {
        assertEquals(3, layout.exitOptionIndex(rootWith(2), false));
    }

    @Test
    void exitOptionIndex_withBack_isChildrenPlusTwo() {
        assertEquals(3, layout.exitOptionIndex(rootWith(1), true));
    }
}
