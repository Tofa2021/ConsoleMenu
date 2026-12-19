package io.github.tofa2021.core;

/**
 * Decorator that protects an {@link Executable} with a {@link Guard}.
 * Guarantees that {@link Guard#onExit()} is always called, even if access is denied
 * or the delegate throws an exception.
 */
public final class GuardedExecutable implements Executable {
    private final Guard guard;
    private final Executable delegate;

    public GuardedExecutable(Guard guard, Executable delegate) {
        this.guard = guard;
        this.delegate = delegate;
    }

    @Override
    public void execute() {
        if (!guard.pass()) {
            guard.onExit();
            return;
        }
        try {
            delegate.execute();
        } finally {
            guard.onExit();
        }
    }

    @Override
    public String getTitle() {
        return delegate.getTitle();
    }
}
