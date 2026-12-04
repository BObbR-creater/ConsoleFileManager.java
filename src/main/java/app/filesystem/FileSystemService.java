package app.filesystem;

import java.io.File;
import java.util.List;

public interface FileSystemService {

    List<String> listFiles();

    File currentFolder();

    File changeDir(String arg);

    String read(String arg);

    void createFile(String arg);

    void createDir(String arg);

    void createDirs(String arg);

    void copy(String firstArg, String secondArg);

    void move(String from, String to);

    void delete(String arg);
}