package io.github.tofa2021.core.render;

import io.github.tofa2021.core.MenuBuilder;
import io.github.tofa2021.core.node.MenuNode;
import io.github.tofa2021.core.render.label.LabelSupplier;
import io.github.tofa2021.io.OutputService;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RenderServiceTest {

    private final MenuLayout layout = new MenuLayout();
    private final LabelSupplier labels = type -> switch (type) {
        case BACK -> "Back";
        case EXIT -> "Exit";
    };

    @Test
    void render_rootMenu_printsTitleChildrenAndExit() {
        List<String> out = new ArrayList<>();
        OutputService output = new OutputService(out::add);
        RenderService render = new RenderService(output, layout, labels);

        MenuNode root = MenuBuilder.menu("Root")
                .action("First", () -> {
                })
                .action("Second", () -> {
                })
                .build();

        render.render(root, false);

        assertEquals(List.of(
                "Root",
                "1) First",
                "2) Second",
                "3) Exit"
        ), out);
    }

    @Test
    void render_subMenu_printsBackAndExit() {
        List<String> out = new ArrayList<>();
        OutputService output = new OutputService(out::add);
        RenderService render = new RenderService(output, layout, labels);

        MenuNode sub = MenuBuilder.menu("Sub")
                .action("Only", () -> {
                })
                .build();

        render.render(sub, true);

        assertEquals(List.of(
                "Sub",
                "1) Only",
                "2) Back",
                "3) Exit"
        ), out);
    }
}
