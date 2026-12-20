package io.github.tofa2021.core;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GuardedExecutableTest {

    @Mock
    private Guard guard;

    @Mock
    private Executable delegate;

    @Test
    void execute_whenGuardFails_callsOnExitOnceAndSkipsDelegate() {
        when(guard.pass()).thenReturn(false);
        GuardedExecutable guarded = new GuardedExecutable(guard, delegate);

        guarded.execute();

        verify(delegate, never()).execute();
        verify(guard, times(1)).onExit();
    }

    @Test
    void execute_whenGuardPasses_executesDelegateThenOnExit() {
        when(guard.pass()).thenReturn(true);
        GuardedExecutable guarded = new GuardedExecutable(guard, delegate);

        guarded.execute();

        InOrder inOrder = inOrder(guard, delegate);
        inOrder.verify(guard).pass();
        inOrder.verify(delegate).execute();
        inOrder.verify(guard).onExit();
        verifyNoMoreInteractions(guard, delegate);
    }

    @Test
    void execute_whenDelegateThrows_stillCallsOnExitOnce() {
        when(guard.pass()).thenReturn(true);
        doThrow(new RuntimeException("boom")).when(delegate).execute();
        GuardedExecutable guarded = new GuardedExecutable(guard, delegate);

        assertThrows(RuntimeException.class, guarded::execute);

        verify(delegate, times(1)).execute();
        verify(guard, times(1)).onExit();
    }

    @Test
    void execute_whenGuardFails_doesNotCallDelegateEvenIfItWouldThrow() {
        when(guard.pass()).thenReturn(false);
        GuardedExecutable guarded = new GuardedExecutable(guard, delegate);

        guarded.execute();

        verify(delegate, never()).execute();
        verify(guard).onExit();
    }
}
