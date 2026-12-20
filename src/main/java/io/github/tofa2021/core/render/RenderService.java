package io.github.tofa2021.core.render;

import io.github.tofa2021.core.node.ActionNode;
import io.github.tofa2021.core.node.MenuNode;
import io.github.tofa2021.core.node.Node;
import io.github.tofa2021.core.node.NodeData;
import io.github.tofa2021.core.render.label.LabelSupplier;
import io.github.tofa2021.core.render.label.LabelType;
import io.github.tofa2021.io.OutputService;

import java.util.List;

public final class RenderService {
    private final OutputService outputService;
    private final MenuLayout menuLayout;
    private final LabelSupplier labelSupplier;

    public RenderService(OutputService outputService, MenuLayout menuLayout, LabelSupplier labelSupplier) {
        this.outputService = outputService;
        this.menuLayout = menuLayout;
        this.labelSupplier = labelSupplier;
    }

    public void render(Node node, boolean canBack) {
        switch (node) {
            case MenuNode menu -> renderMenu(menu, canBack);
            case ActionNode action -> renderAction(action);
            default -> throw new IllegalStateException("Unknown node " + node.getClass());
        }
    }

    private void renderMenu(MenuNode menu, boolean canBack) {
        NodeData data = menu.getData();
        outputService.print(data.title());

        List<Node> children = menu.getChildren();
        for (int i = 0; i < children.size(); i++) {
            outputService.print((i + 1) + ") " + children.get(i).getData().title());
        }

        int backIndex = menuLayout.backOptionIndex(menu, canBack);
        if (backIndex > 0) {
            outputService.print(backIndex + ") " + labelSupplier.get(LabelType.BACK));
        }
        int exitIndex = menuLayout.exitOptionIndex(menu, canBack);
        outputService.print(exitIndex + ") " + labelSupplier.get(LabelType.EXIT));
    }

    private void renderAction(ActionNode action) {
        outputService.print(action.getData().title());
    }
}
