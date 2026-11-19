package app.ConsolePackage;

import app.CommandProcessingPackage.CommandExecutor;

import java.io.File;
import java.util.Scanner;

public class Console {
    String input;

    Scanner scanner = new Scanner(System.in);
    CommandExecutor executor = new CommandExecutor();

    public Console() {
        File startDir = new File("home/mike");
        if (!startDir.exists()) {
            startDir.mkdirs();
        }
    }

    public void start() {
        System.out.println("Введите 'help' для списка команд, 'exit' для выхода.");
        System.out.print(">>$ ");
        while (true) {
            input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.print(">>$ ");
                continue;
            }
            if (input.equalsIgnoreCase("exit")){
                break;
            }
            executor.execute(input);
            System.out.print(">>$ ");
        }
    }

}
