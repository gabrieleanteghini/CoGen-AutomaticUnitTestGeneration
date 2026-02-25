package cn.attackme.myuploader.utils;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class generateFileNameTest {

    @Test
    public void testGenerateFileName() {
        String fileName = FileUtils.generateFileName();
        assertNotNull(fileName);
        assertEquals(36, fileName.length());
    }
}
