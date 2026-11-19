package app.FileSystemServicePackage;

import java.io.File;

public interface FileSystemService {

    void listFiles(); //ls!!!!!!!!!!!!!!

    String currentFolder(); //pwd!!!!!!!!!!!!!!!!!!!!

    File changeFolder(String arg); //cd!!!!!!!!!!!!!!!!!!!!!

    void readFile(String arg); //cat!!!!!!!!!!!!!!!!!!!!

    void createFile(String arg); //touch!!!!!!!!!!!!!!!!!!!!!!!!!!!!

    void createFolder(String arg); //mkdir

    void createFolders(String arg);

    void copy(String firstArg, String secondArg); //cp

    void move(String from, String To); //mv

    void deleteFile(String arg); //rm!!!!!!!!!!!!!!!!!!!!!!!

    void help();
}
