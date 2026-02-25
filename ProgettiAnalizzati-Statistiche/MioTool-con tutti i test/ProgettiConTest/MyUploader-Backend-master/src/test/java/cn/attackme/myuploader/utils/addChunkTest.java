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

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class addChunkTest {

    @Test
    public void testAddChunk() {
        // Test case 1 - adding chunk for a new key
        String key1 = "key1";
        int chunk1 = 0;

        UploadUtils.addChunk(key1, chunk1);
        assertTrue(UploadUtils.isExist(key1));
        assertTrue(UploadUtils.isUploaded(key1));

        // Test case 2 - adding chunk for an existing key
        String key2 = "key2";
        int chunk2 = 2;

        UploadUtils.addChunk(key2, chunk2);
        assertTrue(UploadUtils.isExist(key2));
        assertFalse(UploadUtils.isUploaded(key2));
    }
    
    @Test
    public void testAddChunk_NotExist() {
        // Test case 3 - adding chunk for a key that does not exist
        String key3 = "key3";
        int chunk3 = 2;

        UploadUtils.addChunk(key3, chunk3);
        assertTrue(UploadUtils.isExist(key3));
        assertFalse(UploadUtils.isUploaded(key3));
    }

    @Test
    public void testAddChunk_InvalidChunk() {
        // Test case 4 - adding an invalid chunk number
        String key4 = "key4";
        int chunk4 = -1;

        assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
            UploadUtils.addChunk(key4, chunk4);
        });

        assertFalse(UploadUtils.isExist(key4));
        assertFalse(UploadUtils.isUploaded(key4));
    }
}

public class addChunkTest {

    private static class Value {
        String name;
        boolean[] status;

        Value(int n) {
            this.name = generateFileName();
            this.status = new boolean[n];
        }
    }

    private static Map<String, Value> chunkMap = new HashMap<>();

    public static boolean isUploaded(String key) {
        if (isExist(key)) {
            for (boolean b : chunkMap.get(key).status) {
                if (!b) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    private static boolean isExist(String key) {
        return chunkMap.containsKey(key);
    }

    public static void addChunk(String key, int chunk) {
        chunkMap.get(key).status[chunk] = true;
    }

    public static void removeKey(String key) {
        if (isExist(key)) {
            chunkMap.remove(key);
        }
    }

    public static String getFileName(String key, int chunks) {
        if (!isExist(key)) {
            synchronized (UploadUtils.class) {
                if (!isExist(key)) {
                    chunkMap.put(key, new Value(chunks));
                }
            }
        }
        return chunkMap.get(key).name;
    }
}
