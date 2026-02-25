package cn.attackme.myuploader.dao;

import static org.junit.Assert.*;

import org.junit.Test;
import org.springframework.boot.test.context.SpringBootTest;

public class deleteByIdTest {

    private FileDao fileDao;

    @BeforeEach
    public void setUp() {
        fileDao = new FileDaoImpl();
    }

    @Test
    public void testDeleteById() {
        // Create a new File object
        File file = new File();
        file.setId(1L);

        // Save the file
        int result = fileDao.save(file);
        assertEquals(1, result);

        // Delete the file by ID
        int deleteResult = fileDao.deleteById(file.getId());
        assertEquals(1, deleteResult);

        // Check if the file is still present by getting it by ID
        File retrievedFile = fileDao.getById(file.getId());
        assertNull(retrievedFile);
    }

    @Test
    public void testDeleteById_NonexistentId_ReturnsZero() {
        // Attempt to delete a file with a nonexistent ID
        int deleteResult = fileDao.deleteById(99L);

        assertEquals(0, deleteResult);
    }

    @Test
    public void testDeleteById_InvalidId_ReturnsZero() {
        // Attempt to delete a file with an invalid ID
        int deleteResult = fileDao.deleteById(-1L);

        assertEquals(0, deleteResult);
    }

    @Test
    public void testDeleteById_NullId_ReturnsZero() {
        // Attempt to delete a file with a null ID
        int deleteResult = fileDao.deleteById(null);

        assertEquals(0, deleteResult);
    }

    @Test
    public void testDeleteById_ValidId_ReturnsOne() {
        // Create a new File object
        File file = new File();
        file.setId(2L);

        // Save the file
        int saveResult = fileDao.save(file);
        assertEquals(1, saveResult);

        // Delete the file by ID
        int deleteResult = fileDao.deleteById(file.getId());
        assertEquals(1, deleteResult);

        // Check if the file is still present by getting it by ID
        File retrievedFile = fileDao.getById(file.getId());
        assertNull(retrievedFile);
    }
}
