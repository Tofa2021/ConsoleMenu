package io.github.tofa2021.core.node;

public final class MenuNode extends Node {
    public MenuNode(NodeData data) {
        super(data);
    }

    @Override
    public boolean isAction() {
        return false;
    }
}
