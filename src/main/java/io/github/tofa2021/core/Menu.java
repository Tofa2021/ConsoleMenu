package io.github.tofa2021.core;

import io.github.tofa2021.io.InputService;
import io.github.tofa2021.io.OutputManager;

import java.util.List;

/**
 * Interactive console menu loop that renders numbered options and executes user selections.
 * Automatically appends an exit option as the last item.
 */
public final class Menu implements Executable {
    private final InputService inputService;
    private final OutputManager outputManager;
    private final String title;
    private final String startMenuText;
    private final List<Executable> executables;
    private final ExitExecutable exitExecutable;
    private boolean isRunning = false;

    public Menu(
            InputService inputService,
            OutputManager outputManager,
            String title,
            String startMenuText,
            List<Executable> executables,
            String exitTitle
    ) {
        this.inputService = inputService;
        this.outputManager = outputManager;
        this.title = title;
        this.startMenuText = startMenuText;
        this.executables = List.copyOf(executables);
        this.exitExecutable = new ExitExecutable(exitTitle);
    }

    @Override
    public void execute() {
        isRunning = true;
        while (isRunning) {
            showMenu();
            selectAction();
        }
    }

    private void showMenu() {
        outputManager.print(title);
        outputManager.print(startMenuText);
        for (int i = 0; i < executables.size(); i++) {
            outputManager.print((i + 1) + ") " + executables.get(i).getTitle());
        }
        outputManager.print((executables.size() + 1) + ") " + exitExecutable.getTitle());
    }

    private void selectAction() {
        int index = inputService.scanRangeInt(1, executables.size() + 1) - 1;
        if (index == executables.size()) {
            exitExecutable.execute();
            return;
        }

        executables.get(index).execute();
    }

    @Override
    public String getTitle() {
        return title;
    }

    public final class ExitExecutable implements Executable {
        private final String exitTitle;

        public ExitExecutable(String exitTitle) {
            this.exitTitle = exitTitle;
        }

        @Override
        public void execute() {
            isRunning = false;
        }

        @Override
        public String getTitle() {
            return exitTitle;
        }
    }
}
