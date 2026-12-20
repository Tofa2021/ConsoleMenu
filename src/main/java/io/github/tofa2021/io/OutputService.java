package io.github.tofa2021.io;

import java.util.Collection;
import java.util.List;
import java.util.function.Function;

public class OutputService {
    private final OutputManager out;

    public OutputService(OutputManager out) {
        this.out = out;
    }

    public OutputService() {
        this.out = new SystemOutOutputManager();
    }

    public void print(String text) {
        out.print(text);
    }

    public <T> void printNumericList(List<T> elements, Function<T, String> mapper) {
        for (int i = 0; i < elements.size(); i++) {
            out.print((i + 1) + ") " + mapper.apply(elements.get(i)));
        }
    }

    public <T> void printList(Collection<T> elements, Function<T, String> mapper) {
        for (T element : elements) {
            out.print(mapper.apply(element));
        }
    }

    public <T> boolean printNumericListOrEmpty(List<T> elements, Function<T, String> mapper, String emptyMessage) {
        if (elements.isEmpty()) {
            out.print(emptyMessage);
            return false;
        }
        printNumericList(elements, mapper);
        return true;
    }

    public <T> boolean printListOrEmpty(List<T> elements, Function<T, String> mapper, String emptyMessage) {
        if (elements.isEmpty()) {
            out.print(emptyMessage);
            return false;
        }
        printList(elements, mapper);
        return true;
    }
}
