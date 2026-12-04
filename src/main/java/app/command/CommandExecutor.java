package app.command;

import app.filesystem.FileSystemService;

import java.util.Arrays;
import java.util.List;

public class CommandExecutor {

    private final FileSystemService fileSystem;

    public CommandExecutor(FileSystemService fileSystem) {
        this.fileSystem = fileSystem;
    }

    public void execute(String resultingString) {
        String[] tokens = resultingString.trim().split("\\s+");
        String command = tokens[0];
        String[] argumentArr = Arrays.copyOfRange(tokens, 1, tokens.length);
        try {
            switch (command) {
                case "ls":
                    List<String> files;
                    files = fileSystem.listFiles();
                    if (files.isEmpty()) {
                        System.out.println("Папка пуста");
                    } else {
                        for (String file : files) {
                            System.out.println(file);
                        }
                    }
                    break;
                case "pwd":
                    System.out.println(fileSystem.currentFolder());
                    break;
                case "cd":
                    if (sort(argumentArr, 1, "cd 'dir' (or dir/dir2)")) {
                        fileSystem.changeDir(argumentArr[0]);
                    }
                    break;
                case "cat":
                    if (sort(argumentArr, 1, "cat 'file.txt'")) {
                        String textInFile = fileSystem.read(argumentArr[0]);
                        System.out.println(textInFile);
                    }
                    break;
                case "touch":
                    if (sort(argumentArr, 1, "touch 'file'")) {
                        if (argumentArr.length >= 2) {
                            fileSystem.createFile(argumentArr[argumentArr.length - 1]);
                        } else {
                            fileSystem.createFile(argumentArr[0]);
                        }
                        System.out.println("Файл успешно создан");
                    }
                    break;
                case "mkdir":
                    if (sort(argumentArr, 1, "mkdir 'dir'")) {
                        fileSystem.createDir(argumentArr[0]);
                        System.out.println("Директория успешно создана");
                    }
                    break;
                case "mkdirs":
                    if (sort(argumentArr, 1, "mkdirs 'dir/dir2...'")) {
                        fileSystem.createDirs(argumentArr[0]);
                        System.out.println("Директория успешно создана");
                    }
                    break;
                case "cp":
                    if (sort(argumentArr, 2, "cp <from> <to>")) {
                        fileSystem.copy(argumentArr[0], argumentArr[1]);
                        System.out.println("Успешное копирование");
                    }
                    break;
                case "mv":
                    if (sort(argumentArr, 2, "mv <from> <to>")) {
                        fileSystem.move(argumentArr[0], argumentArr[1]);
                        System.out.println("Успешное перемещение");
                    }
                    break;
                case "rm":
                    if (sort(argumentArr, 1, "rm 'file' (or dir)")) {
                        fileSystem.delete(argumentArr[0]);
                        System.out.println("Успешное удаление");
                    }
                    break;
                case "help":
                    printHelp();
                    break;
                default:
                    System.out.println("Неверный синтаксис, попробуйте команду 'help' ");
                    break;
            }
        } catch (RuntimeException e) {
            System.out.println("Ошибка: " + e.getMessage());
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

    private void printHelp() {
        System.out.println("""
                Доступные команды:
                  ls                     — показать содержимое текущей папки
                  pwd                    — вывести путь текущей папки
                  cd <папка>             — перейти в папку (cd .. — на уровень выше)
                  cat <файл.txt>         — прочитать текстовый файл
                  touch <файл>           — создать новый файл
                  mkdir <папка>          — создать папку
                  mkdirs <путь>          — создать папку со всеми вложенными
                  cp <откуда> <куда>     — скопировать файл (до 100 МБ)
                  mv <откуда> <куда>     — переместить/переименовать файл (до 100 МБ)
                  rm <файл>              — удалить файл или папку
                  exit                   — выйти из программы
                  help                   — показать эту справку""");
    }

}
