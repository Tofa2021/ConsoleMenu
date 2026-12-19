package io.github.tofa2021.core;

/**
 * Check executed before and after an {@link Executable}.
 */
public interface Guard {
    /**
     * Checks whether the guarded action is allowed to execute.
     *
     * @return {@code true} if execution is permitted, {@code false} otherwise
     */
    boolean pass();

    /**
     * Cleanup callback invoked when execution finishes or is rejected by {@link #pass()}.
     */
    default void onExit() {
    }
}
