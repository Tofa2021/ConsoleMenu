package org.example.core;

public interface Guard {
    boolean pass();

    default void onExit() {
    }
}
