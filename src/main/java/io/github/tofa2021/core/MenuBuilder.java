package io.github.tofa2021.core;

import io.github.tofa2021.core.node.ActionNode;
import io.github.tofa2021.core.node.MenuNode;
import io.github.tofa2021.core.node.Node;
import io.github.tofa2021.core.node.NodeData;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

public final class MenuBuilder {
    private final NodeData data;
    private final List<Node> children = new ArrayList<>();

    private MenuBuilder(String title) {
        this.data = new NodeData(title);
    }

    public static MenuBuilder menu(String title) {
        return new MenuBuilder(title);
    }

    public MenuBuilder action(String title, Executable action) {
        children.add(new ActionNode(new NodeData(title), action));
        return this;
    }

    public MenuBuilder action(Action action) {
        children.add(new ActionNode(new NodeData(action.getTitle()), action));
        return this;
    }

    public MenuBuilder submenu(String title, Consumer<MenuBuilder> config) {
        Objects.requireNonNull(config, "config");
        MenuBuilder sub = new MenuBuilder(title);
        config.accept(sub);
        children.add(sub.build());
        return this;
    }

    public MenuBuilder node(Node child) {
        children.add(Objects.requireNonNull(child, "child"));
        return this;
    }

    public MenuNode build() {
        if (children.isEmpty()) {
            throw new IllegalStateException("Menu must have at least one child");
        }
        MenuNode node = new MenuNode(data);
        children.forEach(node::addChild);
        return node;
    }
}
