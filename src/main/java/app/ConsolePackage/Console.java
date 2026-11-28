package app.ConsolePackage;

import app.CommandProcessingPackage.CommandExecutor;
import app.FileSystemServicePackage.FileSystemServiceImpl;

import java.util.Scanner;

public class Console {
    private final Scanner scan = new Scanner(System.in);
    private final FileSystemServiceImpl fileSystemService = new FileSystemServiceImpl();
    private final CommandExecutor executor = new CommandExecutor(fileSystemService);

    public Console() {
        if (!fileSystemService.getCurrentDirectory().exists()) {
            fileSystemService.getCurrentDirectory().mkdirs();
        }
    }

    public void start() {
        String input;
        System.out.println("Введите 'help' для списка команд, 'exit' для выхода.");

        prompt();
        while (scan.hasNextLine()) {

            input = scan.nextLine().trim();

            if (input.isEmpty()) {
                prompt();
                continue;
            }
            if (input.equalsIgnoreCase("exit")) {
                break;
            }
            executor.execute(input);
            prompt();
        }
        scan.close();
    }

    private void prompt() {
        System.out.print(">>$ ");
    }

}
