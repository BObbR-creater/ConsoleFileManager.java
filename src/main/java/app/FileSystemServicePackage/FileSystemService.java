package app.FileSystemServicePackage;

import java.io.File;
import java.util.List;

public interface FileSystemService {

    List<String> listFiles();

    File currentFolder();

    File change(String arg);

    String read(String arg);

    void create(String arg);

    void createD(String arg);

    void createDs(String arg);

    void copy(String firstArg, String secondArg);

    void move(String from, String to);

    void delete(String arg);
}