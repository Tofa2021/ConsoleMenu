package io.github.tofa2021.core.node;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public abstract class Node {
    private final List<Node> children = new ArrayList<>();
    private final NodeData data;
    private Node parent;

    public Node(NodeData data) {
        this.data = Objects.requireNonNull(data);
    }

    public final void addChild(Node child) {
        Objects.requireNonNull(child, "child");
        if (child == this) {
            throw new IllegalArgumentException("Node cannot be its own child");
        }
        if (child.parent != null) {
            throw new IllegalStateException("Child already has a parent");
        }
        child.parent = this;
        children.add(child);
    }

    public NodeData getData() {
        return data;
    }

    public Node getChild(int index) {
        return children.get(index);
    }

    public Node getParent() {
        return parent;
    }

    public List<Node> getChildren() {
        return List.copyOf(children);
    }

    public boolean isLeaf() {
        return children.isEmpty();
    }

    public boolean isRoot() {
        return parent == null;
    }

    public abstract boolean isAction();
}
