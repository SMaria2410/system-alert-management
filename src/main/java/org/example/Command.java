package org.example;

import java.util.List;

public abstract class Command {
    //metoda din clasa abstracta din care deriveaza cele 2 comenzi
    public abstract void execute(CommandsPlatform platform, List<String> params, int lineNumber);
}
