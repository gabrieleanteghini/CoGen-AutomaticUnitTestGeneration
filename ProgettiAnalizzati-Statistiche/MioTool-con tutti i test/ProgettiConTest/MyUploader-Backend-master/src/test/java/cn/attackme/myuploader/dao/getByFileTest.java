package cn.attackme.myuploader.dao;

import static org.junit.Assert.*;

import org.junit.Test;
import org.springframework.boot.test.context.SpringBootTest;

import cn.attackme.myuploader.model.File;

public class getByFileTest {

    private FileDao fileDao;
    private File testFile;

    @BeforeEach
    public void setUp() {
        fileDao = new FileDao();
        testFile = new File();
        testFile.setId(1L);
        testFile.setName("test.txt");
    }

    @Test
    public void testGetByFile() {
        File result = fileDao.getByFile(testFile);
        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    public void testGetByFile_WithNull() {
        File result = fileDao.getByFile(null);
        assertNull(result);
    }

    @Test
    public void testGetByFile_WithNonexistentFile() {
        File nonExistentFile = new File();
        nonExistentFile.setId(2L);
        nonExistentFile.setName("nonexistent.txt");

        File result = fileDao.getByFile(nonExistentFile);
        assertNull(result);
    }

    @Test
    public void testGetByFile_WithEmptyFile() {
        File emptyFile = new File();

        File result = fileDao.getByFile(emptyFile);
        assertNull(result);
    }

    // Add more test scenarios as needed

    @Test
    public void testGetByFile() {
        File file = new File();
        file.setId(1L);

        File result = fileDao.getByFile(file);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        // Add more assertions as needed
    }
}
