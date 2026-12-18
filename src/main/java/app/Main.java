package app;

import app.command.CommandExecutor;
import app.console.Console;
import app.filesystem.FileSystemService;
import app.filesystem.FileSystemServiceImpl;

public class Main {
    public static void main(String[] args) {
        FileSystemService fileSystem = new FileSystemServiceImpl();
        Console console = new Console(new CommandExecutor(fileSystem));
        System.out.println("Файловый менеджер запущен");
        console.start();
    }
}