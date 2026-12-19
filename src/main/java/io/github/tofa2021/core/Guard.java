package io.github.tofa2021.core;

public interface Guard {
    boolean pass();

    default void onExit() {
    }
}
