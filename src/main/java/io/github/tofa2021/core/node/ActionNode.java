package io.github.tofa2021.core.node;

import io.github.tofa2021.core.Executable;

import java.util.Objects;

public final class ActionNode extends Node {
    private final Executable action;

    public ActionNode(NodeData data, Executable action) {
        super(data);
        this.action = Objects.requireNonNull(action, "action");
    }

    public void execute() {
        action.execute();
    }

    @Override
    public boolean isAction() {
        return true;
    }
}
