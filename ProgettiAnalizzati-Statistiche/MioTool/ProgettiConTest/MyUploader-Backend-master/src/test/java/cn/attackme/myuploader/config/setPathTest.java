package cn.attackme.myuploader.config;

import static org.junit.Assert.assertEquals;

import org.junit.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class setPathTest {

    UploadConfig uploadConfig = new UploadConfig();

    @Test
    public void testSetPath() {
        String path = "testPath";
        uploadConfig.setPath(path);
        assertEquals(path, UploadConfig.path);
    }
}
