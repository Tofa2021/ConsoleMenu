package io.github.tofa2021.core;

public abstract class Action implements Executable {
    private final String title;

    protected Action(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
