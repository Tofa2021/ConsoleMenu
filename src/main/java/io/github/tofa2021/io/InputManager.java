package io.github.tofa2021.io;

/**
 * Abstraction for reading raw line input.
 */
@FunctionalInterface
public interface InputManager {
    String scan();
}
