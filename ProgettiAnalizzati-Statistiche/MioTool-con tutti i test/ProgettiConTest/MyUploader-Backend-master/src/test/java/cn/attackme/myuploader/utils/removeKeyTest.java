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

public class removeKeyTest {

    @Test
    public void testRemoveKey_notExist() {
        String key = "notExistKey";
        UploadUtils.removeKey(key);
        assertFalse(UploadUtils.isExist(key));
    }

    @Test
    public void testRemoveKey_exist() {
        String key = "existingKey";
        UploadUtils.addChunk(key, 0);
        UploadUtils.removeKey(key);
        assertFalse(UploadUtils.isExist(key));
    }

    @Test
    public void testRemoveKey_duplicateKeysExist() {
        String key = "duplicateKey";
        UploadUtils.addChunk(key, 0);
        int chunks = 5;
        UploadUtils.addChunk(key, chunks-1);
        UploadUtils.removeKey(key);
        assertFalse(UploadUtils.isExist(key));
    }

    @Test
    public void testRemoveKey_emptyMap() {
        String key = "emptyKey";
        UploadUtils.removeKey(key);
        assertFalse(UploadUtils.isExist(key));
    }
}
