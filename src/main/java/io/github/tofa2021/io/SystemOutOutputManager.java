package io.github.tofa2021.io;

public class SystemOutOutputManager implements OutputManager {
    @Override
    public void print(String text) {
        System.out.println(text);
    }
}
