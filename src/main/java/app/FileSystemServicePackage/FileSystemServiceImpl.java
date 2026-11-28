package app.FileSystemServicePackage;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileSystemServiceImpl implements FileSystemService {
    private File currentDirectory = new File("home/user");

    public File getCurrentDirectory() {
        return currentDirectory;
    }

    public void setCurrentDirectory(File currentDirectory) {
        this.currentDirectory = currentDirectory;
    }

    @Override
    public List<String> listFiles() {
        File[] fileArr = currentDirectory.listFiles();
        if (fileArr == null || fileArr.length == 0) {
            throw new RuntimeException("Папка пуста");
        }

        List<String> fileNames = new ArrayList<>();
        for (File item : fileArr) {
            fileNames.add(item.getName());
        }

        return fileNames;
    }

    @Override
    public File currentFolder() {
        return currentDirectory;
    }

    @Override
    public File change(String arg) {

        if (arg.equalsIgnoreCase("..")) {
            if (currentDirectory.getParentFile() != null) {
                currentDirectory = new File(currentDirectory.getParent());
                return currentDirectory;
            } else {
                throw new RuntimeException("Родительской директории не обнаружено");
            }
        }

        File fileExistsDir = new File(arg);

        if (fileExistsDir.isAbsolute()) {
            if (fileExistsDir.exists() && fileExistsDir.isDirectory()) {
                currentDirectory = new File(arg);
            } else if (!fileExistsDir.exists()) {
                throw new RuntimeException("Папки не существует");
            } else if (!fileExistsDir.isDirectory()) {
                throw new RuntimeException("это файл, а не папка");
            }
        } else {
            File currentFileDir = new File(currentDirectory, arg);
            if (currentFileDir.exists() && currentFileDir.isDirectory()) {
                currentDirectory = currentFileDir;
            } else if (!currentFileDir.exists()) {
                throw new RuntimeException("Папки не существует");
            } else {
                throw new RuntimeException("Это файл, а не папка");
            }
        }
        return currentDirectory;
    }


    @Override
    public String read(String arg) {
        File file = new File(arg);
        if (!file.isAbsolute()) {
            file = new File(currentDirectory, arg);
        }

        if (!file.exists() || !file.isFile()) {
            throw new RuntimeException("Файла не существует или это папка");
        }

        String f = file.getName();
        if (!f.endsWith(".txt") && !f.endsWith(".TXT")) {
            throw new RuntimeException("Это не текстовый файл '*.txt'");
        }

        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        } catch (IOException e) {
            throw new RuntimeException("Ошибка доступа к файлу");
        }
        return content.toString();
    }

    @Override
    public void create(String arg) {
        if (arg == null || arg.trim().isEmpty()) {
            throw new RuntimeException("Недопустимое имя директории");
        }
        File newFile = new File(arg);

        if (!newFile.isAbsolute()) {
            newFile = new File(currentDirectory, arg);
        }

        try {
            if (!newFile.createNewFile()) {
                throw new RuntimeException("Не удалось создать новый файл\n" +
                        "возможно файл уже существует");
            }
        } catch (IOException e) {
            throw new RuntimeException("Ошибка доступа при создании файла" + " " + e);

        }

    }

    @Override
    public void createDs(String arg) {
        if (arg == null || arg.trim().isEmpty()) {
            throw new RuntimeException("Недопустимое имя директории");
        }

        File newFile = new File(arg);
        if (!newFile.isAbsolute()) {
            newFile = new File(currentDirectory, arg);
        }

        if (!newFile.mkdirs()) {
            throw new RuntimeException("Не удалось создать новые директории\n" +
                    "возможно они уже существует");
        }

    }


    @Override
    public void createD(String arg) {
        if (arg == null || arg.trim().isEmpty()) {
            throw new RuntimeException("Недопустимое имя директории");
        }

        File newFile = new File(arg);
        if (!newFile.isAbsolute()) {
            newFile = new File(currentDirectory, arg);
        }

        if (!newFile.mkdir()) {
            throw new RuntimeException("Не удалось создать новую директорию\n" +
                    "возможно она уже существует");
        }
    }

    @Override
    public void copy(String from, String to) {
        if (from == null || from.trim().isEmpty() || to == null || to.trim().isEmpty()) {
            throw new RuntimeException("Не указано имя файла или папки");
        }

        File fromFile = new File(from);
        File toFile = new File(to);

        if (!fromFile.isAbsolute()) {
            fromFile = new File(currentDirectory, String.valueOf(fromFile));
        }

        if (!toFile.isAbsolute()) {
            toFile = new File(currentDirectory, String.valueOf(toFile));
        }

        doCopy(fromFile, toFile);
    }

    @Override
    public void move(String from, String to) {
        if (from == null || from.trim().isEmpty() || to == null || to.trim().isEmpty()) {
            throw new RuntimeException("Не указано имя файла или папки");
        }

        File fromFile = new File(from);
        File toFile = new File(to);

        if (!fromFile.isAbsolute()) {
            fromFile = new File(currentDirectory, from);
        }

        if (!toFile.isAbsolute()) {
            toFile = new File(currentDirectory, to);
        }
        doMove(fromFile, toFile);
    }

    @Override
    public void delete(String arg) {
        if (arg == null || arg.trim().isEmpty()) {
            throw new RuntimeException("Не указано имя файла или папки");
        }

        File newFile = new File(arg);
        if (!newFile.isAbsolute()) {
            newFile = new File(currentDirectory, arg);
        }
        doDel(newFile);
    }

    private void doMove(File from, File to) {
        if (!from.exists()) {
            throw new RuntimeException("Файл не найден");
        }

        if (from.length() > 100000000L) {
            throw new RuntimeException("Файл не должен весить больше 100 мб");
        }

        if (!from.isFile()) {
            throw new RuntimeException("Пока умею перемещать только файлы");
        }

        File destination = to;
        if (to.isDirectory()) {
            destination = new File(to, from.getName());
        }

        if (!from.renameTo(destination)) {
            throw new RuntimeException("Не получилось перенести файл");
        }
    }

    private void doCopy(File from, File to) {
        if (!from.exists()) {
            throw new RuntimeException("Файла " + from + " не существует");
        }

        if (from.length() >= 100000000L) {
            throw new RuntimeException("Размер файла не должен превышать 100 мб");
        }

        if (!from.isFile()) {
            throw new RuntimeException("Пока я не умею копировать папки");
        }

        File destination;
        if (to.isDirectory()) {
            destination = new File(to.getAbsolutePath(), from.getName());
        } else {
            destination = new File(to.getAbsolutePath());
        }

        if (destination.getAbsolutePath().equals(from.getAbsolutePath())) {
            throw new RuntimeException("Нельзя скопировать файл сам в себя");
        }

        try {
            destination.createNewFile();

            if (!from.canRead()) {
                throw new RuntimeException("Не могу прочитать содержимое для копирования");
            }
            try (BufferedReader reader = new BufferedReader(new FileReader(from));
                 FileWriter writer = new FileWriter(destination)) {
                int c;
                while (reader.ready()) {
                    c = reader.read();
                    writer.write(c);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Ошибка доступа к файлу при копирование" + " " + e);
        }
    }

    private void doDel(File file) {
        if (!file.exists()) {
            throw new RuntimeException("Файл или папка не существует");
        }
        File[] filesArray = file.listFiles();
        if (filesArray != null) {
            for (File value : filesArray) {
                doDel(value);
            }
        }
        if (!file.delete()) {
            throw new RuntimeException("Не получилось удалить");
        }
    }
}

