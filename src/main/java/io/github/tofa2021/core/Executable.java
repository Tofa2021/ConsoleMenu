package io.github.tofa2021.core;

/**
 * Represents a menu item or action that can be executed.
 */
public interface Executable {
    void execute();

    String getTitle();
}
