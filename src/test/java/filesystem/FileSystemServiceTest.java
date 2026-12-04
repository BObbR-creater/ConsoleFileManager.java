package filesystem;

import app.filesystem.FileSystemServiceImpl;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FileSystemServiceTest {

    private static FileSystemServiceImpl service;
    private static File file;
    private static File newTestDir;

    @BeforeEach
    public void setUp() throws IOException {
        service = new FileSystemServiceImpl();
        newTestDir = new File("noHome/testUser");
        newTestDir.mkdirs();
        service.setCurrent_directory(newTestDir);

        file = new File(newTestDir, "testFile.txt");
        file.createNewFile();

    }

    @Test
    public void currentFolder_test() {
        assertEquals(new File("noHome/testUser"), service.getCurrent_directory());
    }

    @Test
    public void listFiles_test() {
        assertEquals(List.of("testFile.txt"), service.listFiles());
    }

    @Test
    public void createDir_test_throwsExcep() {
        assertThrows(RuntimeException.class, () -> service.createDir(" "));
    }

    @AfterAll
    public static void cleanUp() {
        file.delete();
        newTestDir.delete();
        newTestDir.getParentFile().delete();


    }

}





