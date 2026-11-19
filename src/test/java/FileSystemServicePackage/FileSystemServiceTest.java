package FileSystemServicePackage;

import app.FileSystemServicePackage.FileSystemServiceImpl;
import org.junit.jupiter.api.*;

import java.io.*;

import static org.junit.jupiter.api.Assertions.*;

class FileSystemServiceTest {

    static FileSystemServiceImpl service;
    static File newDir;

    @BeforeEach
    void setUp() {
        newDir = new File("testSandbox");
        newDir.mkdirs();

        service = new FileSystemServiceImpl();
        service.setCurrentDirectory(newDir);

    }

    @Test
    void createFile_Test() {
        service.createFile("TestFile.txt");
        assertTrue(new File(newDir, "TestFile.txt").exists());
    }


    @Test
    void currentFolder_Test() {
        File exceptedFile = new File(service.currentFolder());
        assertEquals(newDir.getAbsolutePath(), exceptedFile.getAbsolutePath());
    }

    @Test
    void deleteFile_Test() {

        File file = new File(newDir, "TestFile.txt");
        try {
            file.createNewFile();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        service.deleteFile(file.getAbsolutePath());

        assertFalse(file.exists());
    }

    @Test
    void changeFolder_Test() {
        File before = service.getCurrentDirectory();
        service.changeFolder("\\UnexistsFolder");
        File after = service.getCurrentDirectory();

        assertEquals(before.getAbsolutePath(), after.getAbsolutePath());
    }


    @AfterAll
    static void deleteUp() {
        service.deleteFile(newDir.getAbsolutePath());
    }

}
