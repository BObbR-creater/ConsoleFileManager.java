package app.CommandProcessingPackage;

import app.FileSystemServicePackage.FileSystemService;

import java.util.Arrays;

public record CommandExecutor(FileSystemService fileSystem) {

    public void execute(String resultingString) {
        String[] tokens = resultingString.trim().split("\\s+");
        String command = tokens[0];
        String[] argumentArr = Arrays.copyOfRange(tokens, 1, tokens.length);
        switch (command) {
            case "ls":
                fileSystem.listFiles();
                break;
            case "pwd":
                fileSystem.currentFolder();
                break;
            case "cd":
                if (sort(argumentArr, 1, "cd 'dir' (or dir/dir2)")) {
                    fileSystem.changeFolder(argumentArr[0]);
                }
                break;
            case "cat":
                if (sort(argumentArr, 1, "cat 'file.txt'")) {
                    fileSystem.readFile(argumentArr[0]);
                }
                break;
            case "touch":
                if (argumentArr.length >= 2) {
                    fileSystem.createFile(argumentArr[argumentArr.length - 1]);
                }
                if (sort(argumentArr, 1, "touch 'file'")) {
                    fileSystem.createFile(argumentArr[0]);
                }
                break;
            case "mkdir":
                if (sort(argumentArr, 1, "mkdir 'dir'")) {
                    fileSystem.createFolder(argumentArr[0]);
                }
                break;
            case "mkdirs":
                if (sort(argumentArr, 1, "mkdirs 'dir/dir2...'")) {
                    fileSystem.createFolders(argumentArr[0]);
                }
                break;
            case "cp":
                if (sort(argumentArr, 2, "cp <from> <to>")) {
                    fileSystem.copy(argumentArr[0], argumentArr[1]);
                }
                break;
            case "mv":
                if (sort(argumentArr, 2, "mv <from> <to>")) {
                    fileSystem.move(argumentArr[0], argumentArr[1]);
                }
                break;
            case "rm":
                if (sort(argumentArr, 1, "rm 'file' (or dir)")) {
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

    public boolean sort(String[] argument, int quantity, String msg) {
        if (argument.length >= quantity) {
            return true;
        } else {
            System.out.println(msg);
            return false;
        }

    }

}
