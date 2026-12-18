package app.console;

import app.command.CommandExecutor;

import java.util.Scanner;

public class Console {
    private static final String PROMPT = ">>$ ";
    private final Scanner scanner = new Scanner(System.in);
    private final CommandExecutor executor;

    public Console(CommandExecutor executor) {
        this.executor = executor;
    }

    public void start() {
        System.out.println("Введите 'help' для списка команд, 'exit' для выхода.");
        while (true) {
            System.out.print(PROMPT);
            if (!scanner.hasNextLine()) {
                break;
            }
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                continue;
            }
            if (input.equalsIgnoreCase("exit")) {
                break;
            }
            executor.execute(input);
        }
        scanner.close();
    }
}