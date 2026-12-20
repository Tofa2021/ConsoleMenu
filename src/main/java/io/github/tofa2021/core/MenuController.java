package io.github.tofa2021.core;

import io.github.tofa2021.core.node.ActionNode;
import io.github.tofa2021.core.node.Node;
import io.github.tofa2021.core.node.NodeRouteService;
import io.github.tofa2021.core.render.MenuLayout;
import io.github.tofa2021.core.render.RenderService;
import io.github.tofa2021.io.InputService;

/**
 * Start point of console menu.
 * There is a main cycle for menu.
 */
public class MenuController {
    private final InputService inputService;
    private final NodeRouteService nodeRouteService;
    private final RenderService renderService;
    private final MenuLayout menuLayout;
    private boolean running = true;

    public MenuController(InputService inputService, NodeRouteService nodeRouteService, RenderService renderService, MenuLayout menuLayout) {
        this.inputService = inputService;
        this.nodeRouteService = nodeRouteService;
        this.renderService = renderService;
        this.menuLayout = menuLayout;
    }

    public void run() {
        running = true;
        while (running) {
            Node node = nodeRouteService.getCurrentNode();
            boolean canBack = nodeRouteService.canGoPrevious();
            renderService.render(node, canBack);

            int options = menuLayout.optionCount(node, canBack);
            int choice = inputService.scanRangeInt(1, options);

            handleChoice(node, choice, canBack);
        }
    }

    private void handleChoice(Node node, int choice, boolean canBack) {
        int childCount = node.getChildren().size();

        if (choice <= childCount) {
            Node child = node.getChild(choice - 1);
            if (child instanceof ActionNode action) {
                action.execute();
            } else if (!nodeRouteService.next(choice - 1)) {
                throw new IllegalStateException("Failed to navigate to child " + (choice - 1));
            }
            return;
        }

        int backIndex = menuLayout.backOptionIndex(node, canBack);
        if (backIndex > 0 && choice == backIndex) {
            nodeRouteService.previous();
            return;
        }

        int exitIndex = menuLayout.exitOptionIndex(node, canBack);
        if (choice == exitIndex) {
            running = false;
            return;
        }

        throw new IllegalStateException("Unexpected choice: " + choice);
    }
}
