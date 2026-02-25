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

public class isExistTest {

    @Test
    void testIsExistWhenKeyExists() {
        String key = "existing_key";
        UploadUtils.addChunk(key, 0);
        boolean result = UploadUtils.isExist(key);
        assertTrue(result);
    }

    @Test
    void testIsExistWhenKeyDoesNotExist() {
        String key = "non_existing_key";
        boolean result = UploadUtils.isExist(key);
        assertFalse(result);
    }

    @Test
    void testIsExistWhenKeyIsNull() {
        String key = null;
        boolean result = UploadUtils.isExist(key);
        assertFalse(result);
    }

    @Test
    void testIsExistWhenKeyIsEmpty() {
        String key = "";
        boolean result = UploadUtils.isExist(key);
        assertFalse(result);
    }
}
