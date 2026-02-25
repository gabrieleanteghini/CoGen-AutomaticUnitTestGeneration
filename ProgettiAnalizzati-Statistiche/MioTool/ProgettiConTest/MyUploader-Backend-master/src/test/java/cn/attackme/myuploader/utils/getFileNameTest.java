package cn.attackme.myuploader.utils;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.multipart.MultipartFile;

import cn.attackme.myuploader.config.UploadConfig;
import cn.attackme.myuploader.dao.BeforeEach;
import cn.attackme.myuploader.dao.FileDao;
import cn.attackme.myuploader.model.File;
import cn.attackme.myuploader.utils.FileUtils;
import cn.attackme.myuploader.utils.UploadUtils;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

public class getFileNameTest {

    @Test
    public void testGetFileName() {
        String key1 = "key1";
        int chunks1 = 5;
        String fileName1 = UploadUtils.getFileName(key1, chunks1);
        assertNotNull(fileName1);
        assertTrue(fileName1.length() > 0);

        String key2 = "key2";
        int chunks2 = 5;
        String existingFileName2 = "existingFileName2";
        UploadUtils.addChunk(key2, 0);
        UploadUtils.addChunk(key2, 2);
        String fileName2 = UploadUtils.getFileName(key2, chunks2);
        assertEquals(existingFileName2, fileName2);

        String key3 = "key3";
        int chunks3 = 10;
        Thread thread1 = new Thread(() -> {
            String fileName3 = UploadUtils.getFileName(key3, chunks3);
            assertNotNull(fileName3);
        });
        Thread thread2 = new Thread(() -> {
            String fileName3 = UploadUtils.getFileName(key3, chunks3);
            assertNotNull(fileName3);
        });
        thread1.start();
        thread2.start();
    }

    @Test
    public void testGetFileName_NewKey() {
        String key4 = "key4";
        int chunks4 = 5;
        Thread thread1 = new Thread(() -> {
            String fileName4 = UploadUtils.getFileName(key4, chunks4);
            assertNotNull(fileName4);
            assertTrue(fileName4.length() > 0);
        });
        Thread thread2 = new Thread(() -> {
            String fileName4 = UploadUtils.getFileName(key4, chunks4);
            assertNotNull(fileName4);
            assertTrue(fileName4.length() > 0);
        });
        thread1.start();
        thread2.start();
    }

    @Test
    public void testGetFileName_SameKeyDifferentChunks() {
        String key5 = "key5";
        int chunks5_1 = 5;
        int chunks5_2 = 10;
        String fileName5_1 = UploadUtils.getFileName(key5, chunks5_1);
        String fileName5_2 = UploadUtils.getFileName(key5, chunks5_2);
        assertNotNull(fileName5_1);
        assertNotNull(fileName5_2);
    }
}
