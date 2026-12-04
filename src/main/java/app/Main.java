package app;

import app.command.CommandExecutor;
import app.console.Console;
import app.filesystem.FileSystemServiceImpl;

public class Main {
    public static void main(String[] args) {
        System.out.println("Файловый менеджер запущен");
        Console console = new Console(new CommandExecutor(new FileSystemServiceImpl()));
        console.start();
    }
}
