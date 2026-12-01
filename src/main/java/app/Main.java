package app;

import app.console.Console;

public class Main {

    public static void main(String[] args) {

        System.out.println("Файловый менеджер запущен");
        Console console = new Console();
        console.start();

    }

}
