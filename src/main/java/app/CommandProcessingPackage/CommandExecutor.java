package app.CommandProcessingPackage;

import app.FileSystemServicePackage.FileSystemServiceImpl;

import java.util.Arrays;

public class CommandExecutor {
    String[] tokens;
    String command;
    String[] argumentArr;

    FileSystemServiceImpl fileSystem = new FileSystemServiceImpl();

    public void execute(String resultingString) {

        tokens = resultingString.trim().split("\\s+");
        command = tokens[0];
        argumentArr = Arrays.copyOfRange(tokens, 1, tokens.length);
        switch (command) {
            case "ls":
                fileSystem.listFiles();
                break;
            case "pwd":
                fileSystem.currentFolder();
                break;
            case "cd":
                if (argumentArr.length >= 1) {
                    fileSystem.changeFolder(argumentArr[0]);
                }
                break;
            case "cat":
                if (argumentArr.length >= 1) {
                    fileSystem.readFile(argumentArr[0]);
                }
                break;
            case "touch":
                if (argumentArr.length >= 1) {
                    fileSystem.createFile(argumentArr[0]);
                }
                break;
            case "mkdir":
                if (argumentArr.length >= 1) {
                    fileSystem.createFolder(argumentArr[0]);
                }
                break;
            case "mkdirs":
                if (argumentArr.length >= 1) {
                    fileSystem.createFolders(argumentArr[0]);
                }
                break;
            case "cp":
                if (argumentArr.length >= 2) {
                    fileSystem.copy(argumentArr[0], argumentArr[1]);
                } else {
                    System.out.println("cp <откуда> <куда>");
                }
                break;
            case "mv":
                if (argumentArr.length >= 2) {
                    fileSystem.move(argumentArr[0], argumentArr[1]);
                } else {
                    System.out.println("mv <откуда> <куда>");
                }
                break;
            case "rm":
                if (argumentArr.length >= 1) {
                    fileSystem.deleteFile(argumentArr[0]);
                }
                break;
            case "help":
                fileSystem.help();
                break;
            default:
                System.out.println("Неверный синтаксис, попробуйте команду 'help' ");
                break;
        }

    }

}
