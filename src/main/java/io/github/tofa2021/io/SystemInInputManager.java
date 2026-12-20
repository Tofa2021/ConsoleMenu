package io.github.tofa2021.io;

import java.util.Scanner;

public final class SystemInInputManager implements InputManager {
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public String scan() {
        return scanner.nextLine();
    }
}
