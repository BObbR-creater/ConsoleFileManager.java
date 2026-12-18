package app.filesystem;

import java.io.*;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class FileSystemServiceImpl implements FileSystemService {

    public FileSystemServiceImpl() {
        if (!current_directory.exists()) {
            current_directory.mkdirs();
        }
    }

    private File current_directory = new File("home/user");

    public File getCurrent_directory() {
        return current_directory;
    }

    public void setCurrent_directory(File current_directory) {
        this.current_directory = current_directory;
    }

    @Override
    public List<String> listFiles() {

        File[] fileArr = current_directory.listFiles();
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
        return new File(current_directory.getAbsolutePath());
    }

    @Override
    public File changeDir(String arg) {

        File fileExistsDir;
        try {
            fileExistsDir = new File(current_directory, arg).getCanonicalFile();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        if (fileExistsDir.exists()) {
            if (fileExistsDir.isDirectory()) {
                current_directory = new File(fileExistsDir.getPath());
            } else {
                throw new RuntimeException(arg + " не является директорией");
            }
        } else {
            throw new RuntimeException("Директории не обнаружено");
        }

        return current_directory;
    }


    @Override
    public String read(String arg) {
        File file;
        try {
            file = new File(current_directory, arg).getCanonicalFile();
        } catch (IOException e) {
            throw new RuntimeException(e);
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
    public void createFile(String arg) {
        if (arg == null || arg.trim().isEmpty()) {
            throw new RuntimeException("Недопустимое имя файла");
        }

        File newFile;
        try {
            newFile = new File(current_directory, arg).getCanonicalFile();
        } catch (IOException e) {
            throw new RuntimeException(e);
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
    public void createDirs(String arg) {
        if (arg == null || arg.trim().isEmpty()) {
            throw new RuntimeException("Недопустимое имя директории");
        }

        File newFile;
        try {
            newFile = new File(current_directory, arg).getCanonicalFile();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        if (!newFile.mkdirs()) {
            throw new RuntimeException("Не удалось создать новые директории\n" +
                    "возможно они уже существует");
        }

    }


    @Override
    public void createDir(String arg) {
        if (arg == null || arg.trim().isEmpty()) {
            throw new RuntimeException("Недопустимое имя директории");
        }

        File newFile;
        try {
            newFile = new File(current_directory, arg).getCanonicalFile();
        } catch (IOException e) {
            throw new RuntimeException(e);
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

        File fromFile;
        File toFile;
        try {
            fromFile = new File(current_directory, from).getCanonicalFile();
            toFile = new File(current_directory, to).getCanonicalFile();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        doCopy(fromFile, toFile);
    }

    @Override
    public void move(String from, String to) {
        if (from == null || from.trim().isEmpty() || to == null || to.trim().isEmpty()) {
            throw new RuntimeException("Не указано имя файла или папки");
        }

        File fromFile;
        File toFile;
        try {
            fromFile = new File(current_directory, from).getCanonicalFile();
            toFile = new File(current_directory, to).getCanonicalFile();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        doMove(fromFile, toFile);
    }

    @Override
    public void delete(String arg) {
        if (arg == null || arg.trim().isEmpty()) {
            throw new RuntimeException("Не указано имя файла или папки");
        }

        File newFile;
        try {
            newFile = new File(current_directory, arg).getCanonicalFile();
        } catch (IOException e) {
            throw new RuntimeException(e);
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

    private void doCopy(File source, File dest) {
        if (!source.exists()) {
            throw new RuntimeException("Файла " + source + " не существует");
        }

        if (source.length() >= 100000000L) {
            throw new RuntimeException("Размер файла не должен превышать 100 мб");
        }

        if (!source.isFile()) {
            try {
                Files.copy(source.toPath(), dest.toPath());
                System.out.println("Копировать содержимое папки я пока не умею");
                return;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        File destination;
        if (dest.isDirectory()) {
            destination = new File(dest.getAbsolutePath(), source.getName());
        } else {
            destination = new File(dest.getAbsolutePath());
        }

        if (destination.getAbsolutePath().equals(source.getAbsolutePath())) {
            throw new RuntimeException("Нельзя скопировать файл сам в себя");
        }

        try {
            destination.createNewFile();
        } catch (IOException e) {
            throw new RuntimeException("Не удалось создать файл\n" +
                    "для копирования");
        }

        if (!source.canRead()) {
            throw new RuntimeException("Не могу прочитать содержимое для копирования");
        }

        byte[] buffer = new byte[8192];

        try (FileInputStream in = new FileInputStream(source);
             FileOutputStream out = new FileOutputStream(dest)) {

            int bytesRead;
            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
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

