package cn.attackme.myuploader.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class saveTest {
    
    @Test
    void saveTest() {
        // Create an instance of FileDao implementation 
        FileDao fileDao = new FileDaoImpl();

        // Create an instance of File
        File file = new File();

        // Set the properties of the file object

        // Call the save method
        int result = fileDao.save(file);

        // Assert the result
        assertEquals(1, result);
    }
}
