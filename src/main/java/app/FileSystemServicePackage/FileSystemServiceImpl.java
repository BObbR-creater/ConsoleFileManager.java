package app.FileSystemServicePackage;

import java.io.*;

public class FileSystemServiceImpl implements FileSystemService {

    public File getCurrentDirectory() {
        return currentDirectory;
    }

    public void setCurrentDirectory(File currentDirectory) {
        this.currentDirectory = currentDirectory;
    }

    File currentDirectory = new File("home/mike");

    @Override
    public void listFiles() {
        File[] fileArr = currentDirectory.listFiles();
        if (fileArr == null) {
            System.out.println("Папка пуста");
            return;
        }
        if (fileArr.length == 0) {
            System.out.println("Папка пуста");
            return;
        }
        for (File item : fileArr) {
            System.out.println(item.getName());
        }
    }

    @Override
    public String currentFolder() {
        System.out.println(currentDirectory.getAbsolutePath());
        return currentDirectory.getAbsolutePath();
    }

    @Override
    public File changeFolder(String arg) {

        if (currentDirectory.getParentFile() != null) {

            if (arg.equalsIgnoreCase("..")) {
                currentDirectory = new File(currentDirectory.getParent());
                return currentDirectory;
            }
        } else {
            System.out.println("Родительской директории не обнаружено");
        }
        File fileExistsDir = new File(arg);

        if (fileExistsDir.isAbsolute()) {
            if (fileExistsDir.exists() && fileExistsDir.isDirectory()) {
                currentDirectory = new File(arg);
            } else if (!fileExistsDir.exists()) {
                System.out.println("Папки не существует");
            } else if (!fileExistsDir.isDirectory()) {
                System.out.println("Это файл");
            }
        } else {
            File currentFileDir = new File(currentDirectory, arg);
            if (currentFileDir.exists() && currentFileDir.isDirectory()) {
                currentDirectory = new File(currentDirectory, arg);
            } else if (!currentFileDir.exists()) {
                System.out.println("Папки не существует");
            } else {
                System.out.println("Это файл!");
            }
        }


        return currentDirectory;

    }

    @Override
    public void readFile(String arg) {

        File file = new File(arg);
        String f = file.getAbsolutePath();
        if (f.endsWith(".txt") || f.endsWith(".TXT")) {
            if (file.isAbsolute()) {
                doRead(file);
            } else {
                File newFile = new File(currentDirectory, arg);
                doRead(newFile);
            }
        } else {
            System.out.println("Это не файл '*.txt' ");
        }

    }

    @Override
    public void createFile(String arg) {
        if (arg == null || arg.trim().isEmpty()) {
            System.out.println("Недопустимое имя директории");
            return;
        }
        File newFile = new File(arg);
        try {
            if (newFile.isAbsolute()) {
                if (newFile.createNewFile()) {
                    System.out.println("Создан новый файл");
                } else {
                    System.out.println("Не удалось создать новый файл");
                }
            } else {
                newFile = new File(currentDirectory, arg);
                if (newFile.createNewFile()) {
                    System.out.println("Файл создан");
                } else {
                    System.out.println("Не удалось создать файл");
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Ошибка доступа к файлу");
        }

    }

    @Override
    public void createFolders(String arg) {
        if (arg == null || arg.trim().isEmpty()) {
            System.out.println("Недопустимое имя директории");
            return;
        }

        File newFile = new File(arg);
        if (newFile.isAbsolute()) {
            if (newFile.mkdirs()) {
                System.out.println("Директория создана");
            } else {
                System.out.println("Не удалось создать новую директорию");
            }
        } else {
            newFile = new File(currentDirectory, arg);
            if (newFile.mkdirs()) {
                System.out.println("Директория создана");
            } else {
                System.out.println("Не удалось создать новую директорию");
            }
        }

    }


    @Override
    public void createFolder(String arg) {

        if (arg == null || arg.trim().isEmpty()) {
            System.out.println("Недопустимое имя директории");
            return;
        }

        File newFile = new File(arg);
        if (newFile.isAbsolute()) {
            if (newFile.mkdir()) {
                System.out.println("Директория создана");
            } else {
                System.out.println("Не удалось создать новую директорию");
            }
        } else {
            newFile = new File(currentDirectory, arg);
            if (newFile.mkdir()) {
                System.out.println("Директория создана");
            } else {
                System.out.println("Не удалось создать новую директорию");
            }
        }

    }

    @Override
    public void copy(String fromWhere, String toWhere) {
        File fromFile = new File(fromWhere);
        File toFile = new File(toWhere);
        File newFromFile;
        File newToFile;


        if (fromFile.isAbsolute()) {
            newFromFile = new File(fromFile.toURI());
        } else {
            newFromFile = new File(currentDirectory, String.valueOf(fromFile));
        }

        if (toFile.isAbsolute()) {
            newToFile = new File(toFile.toURI());
        } else {
            newToFile = new File(currentDirectory, String.valueOf(toFile));
        }

        сopyFile(newFromFile, newToFile);
    }

    @Override
    public void move(String from, String to) {

        File fromFile = new File(from);
        File toFile = new File(to);

        if (!fromFile.isAbsolute()) {
            fromFile = new File(currentDirectory, from);
        }

        if (!toFile.isAbsolute()) {
            toFile = new File(currentDirectory, to);
        }

        moveFile(fromFile, toFile);

    }

    @Override
    public void deleteFile(String arg) {

        if (arg == null || arg.trim().isEmpty()) {
            System.out.println("Не указано имя файла или папки");
            return;
        }

        File newFile = new File(arg);
        if (newFile.isAbsolute()) {
            deleteFile(newFile);
        } else {
            newFile = new File(currentDirectory, arg);
            deleteFile(newFile);
        }


    }

    public void moveFile(File from, File to) {
        if (from.exists()) {
            if (from.length() < 100000000L) {
                if (from.isFile()) {
                    if (to.exists()) {
                        if (to.isFile()) {
                            if (from.renameTo(to)) {
                                System.out.println("Успешное перемещение");
                            } else {
                                System.out.println("Не получилось перенести ");
                            }
                        } else {
                            File fileDestination = new File(to, from.getName());

                            if (from.renameTo(fileDestination)) {
                                System.out.println("Успешное перемещение");
                            } else {
                                System.out.println("Не получилось перенести ");
                            }
                        }
                    } else {

                        if (from.renameTo(to)) {
                            System.out.println("Успешное перемещение");
                        } else {
                            System.out.println("Не получилось перенести ");
                        }
                    }

                } else {
                    System.out.println("Пока умею перемещать только файлы");
                }
            } else {
                System.out.println("Файл не должен весить больше 100 мб");
            }
        } else {
            System.out.println("Файл не найден");
        }

    }

    public void сopyFile(File source, File destination) {
        if (!source.exists()) {
            System.out.println("Файла " + source + " не существует");
            return;
        }
        if (source.length() >= 100000000L) {
            System.out.println("Размер файла не должен превышать 100 мб");
            return;
        }
        if (!source.isFile()) {
            System.out.println("Пока я не умею копировать папки");
            return;
        }

        File fileDestination;
        if (destination.isDirectory()) {
            fileDestination = new File(destination.getAbsolutePath(), source.getName());
        } else {
            fileDestination = new File(destination.getAbsolutePath());
        }

        if (fileDestination.getAbsolutePath().equals(source.getAbsolutePath())) {
            System.out.println("Нельзя скопировать файл сам в себя");
            return;
        }

        try {
            fileDestination.createNewFile();
        } catch (IOException e) {
            throw new RuntimeException("Не удалось создать файл назначения", e);
        }

        if (!source.canRead()) {
            System.out.println("Не могу прочитать содержимое для копирования в другой файл");
            return;
        }

        try (FileReader reader = new FileReader(source);
             FileWriter writer = new FileWriter(fileDestination)) {
            while (reader.ready()) {
                writer.write(reader.read());
            }
        } catch (IOException e) {
            throw new RuntimeException("Ошибка доступа к файлу", e);
        }
        System.out.println("Скопировано: " + fileDestination.getName());
    }

    public void deleteFile(File file) {
        if (file.exists()) {
            File[] filesArray = file.listFiles();
            if (filesArray != null) {
                for (File value : filesArray) {
                    if (value.isFile()) {
                        value.delete();
                    } else if (value.isDirectory()) {
                        deleteFile(value);
                    }
                }
            }
            if (file.delete()) {
                System.out.println("Успешное удаление!");
            } else {
                System.out.println("Не получилось удалить");
            }
        } else {
            System.out.println("Файл не существует");
        }
    }

    public void doRead(File file) {
        if (file.exists() && file.isFile()) {

            try {
                Reader catReader = new FileReader(file);
                System.out.print("\n");

                while (catReader.ready()) {
                    char textFile = (char) catReader.read();
                    System.out.print(textFile);
                }
                System.out.println(" ");
                catReader.close();
            } catch (IOException e) {
                throw new RuntimeException("Невозможно прочитать файл");
            }

        } else if (!file.exists()) {
            System.out.println("Файла не существует");
        } else if (file.isDirectory()) {
            System.out.println("Это папка");
        }
    }

    public void help() {
        System.out.println("Доступные команды:\n" +
                "  ls                     — показать содержимое текущей папки\n" +
                "  pwd                    — вывести путь текущей папки\n" +
                "  cd <папка>             — перейти в папку (cd .. — на уровень выше)\n" +
                "  cat <файл.txt>         — прочитать текстовый файл\n" +
                "  touch <файл>           — создать новый файл\n" +
                "  mkdir <папка>          — создать папку\n" +
                "  mkdirs <путь>          — создать папку со всеми вложенными\n" +
                "  cp <откуда> <куда>     — скопировать файл (до 100 МБ)\n" +
                "  mv <откуда> <куда>     — переместить/переименовать файл (до 100 МБ)\n" +
                "  rm <файл>              — удалить файл или папку\n" +
                "  exit                   — выйти из программы\n" +
                "  help                   — показать эту справку");
    }

}
