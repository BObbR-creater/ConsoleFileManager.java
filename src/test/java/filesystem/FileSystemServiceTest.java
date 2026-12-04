package filesystem;

import app.filesystem.FileSystemServiceImpl;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FileSystemServiceTest {

    private static final FileSystemServiceImpl service = new FileSystemServiceImpl();
    private static File file;

    @BeforeAll
    public static void setUp() {
        File newTestDir = new File("noHome/testUser");
        newTestDir.mkdirs();
        service.setCurrent_directory(newTestDir);
        file = new File("noHome/testUser/testFile.txt");
    }

    @Test
    public void currentFolder_test() {
        assertEquals(new File("noHome/testUser"),service.getCurrent_directory());
    }

    @Test
    public void changeDir_test(){
        assertEquals(service.getCurrent_directory().getParent(), service.changeDir(".."));
    }

    @AfterAll
    public static void cleanUp() {
        file.delete();
        File f = new File(service.getCurrent_directory().getParent());
        service.delete(String.valueOf(service.getCurrent_directory()));
        service.delete(String.valueOf(f));
    }

}





