package io.github.tofa2021.core;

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
