package io.github.tofa2021.core.render;

import io.github.tofa2021.core.node.Node;

public class MenuLayout {

    public int optionCount(Node node, boolean canBack) {
        return node.getChildren().size() + (canBack ? 1 : 0) + 1;
    }

    public int backOptionIndex(Node node, boolean canBack) {
        return canBack ? node.getChildren().size() + 1 : -1;
    }

    public int exitOptionIndex(Node node, boolean canBack) {
        return node.getChildren().size() + (canBack ? 2 : 1);
    }
}
