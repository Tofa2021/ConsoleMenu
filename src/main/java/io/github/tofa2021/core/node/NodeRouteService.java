package io.github.tofa2021.core.node;

import java.util.List;
import java.util.Objects;

public final class NodeRouteService {
    private Node currentNode;

    public NodeRouteService(Node root) {
        this.currentNode = requireMenuNode(root);
    }

    private static Node requireMenuNode(Node node) {
        Objects.requireNonNull(node, "root");
        if (node.isAction()) {
            throw new IllegalArgumentException("Root must be a MenuNode");
        }
        return node;
    }

    public boolean canGoNext() {
        return !currentNode.isLeaf();
    }

    public boolean canGoPrevious() {
        return !currentNode.isRoot();
    }

    /**
     * Route to child MenuNode by index.
     *
     * @return {@code true} if it routed and {@code false} if route is impossible or child is ActionNode.
     */
    public boolean next(int index) {
        if (!canGoNext()) {
            return false;
        }

        List<Node> children = currentNode.getChildren();
        if (index < 0 || index >= children.size()) {
            return false;
        }

        Node child = children.get(index);
        if (child.isAction()) {
            return false;
        }

        currentNode = child;
        return true;
    }

    public boolean previous() {
        if (!canGoPrevious()) {
            return false;
        }

        currentNode = currentNode.getParent();
        return true;
    }

    public Node getCurrentNode() {
        return currentNode;
    }

    public void reset(Node root) {
        this.currentNode = requireMenuNode(root);
    }
}
