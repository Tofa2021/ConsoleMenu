package io.github.tofa2021.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GuardedExecutableTest {

    @Mock
    private Guard guard;

    @Mock
    private Executable delegate;

    @Test
    void execute_whenGuardFails_callsOnExitAndSkipsDelegate() {
        when(guard.pass()).thenReturn(false);
        GuardedExecutable guarded = new GuardedExecutable(guard, delegate);

        guarded.execute();

        verify(delegate, never()).execute();
        verify(guard).onExit();
    }

    @Test
    void execute_whenGuardPasses_executesDelegateAndCallsOnExit() {
        when(guard.pass()).thenReturn(true);
        GuardedExecutable guarded = new GuardedExecutable(guard, delegate);

        guarded.execute();

        InOrder inOrder = inOrder(guard, delegate);
        inOrder.verify(guard).pass();
        inOrder.verify(delegate).execute();
        inOrder.verify(guard).onExit();
    }

    @Test
    void execute_whenDelegateThrowsException_stillCallsOnExit() {
        when(guard.pass()).thenReturn(true);
        doThrow(new RuntimeException("boom")).when(delegate).execute();
        GuardedExecutable guarded = new GuardedExecutable(guard, delegate);

        assertThrows(RuntimeException.class, guarded::execute);
        verify(guard).onExit();
    }

    @Test
    void getTitle_delegatesToWrappedExecutable() {
        when(delegate.getTitle()).thenReturn("Secret Action");
        GuardedExecutable guarded = new GuardedExecutable(guard, delegate);

        assertEquals("Secret Action", guarded.getTitle());
    }
}
