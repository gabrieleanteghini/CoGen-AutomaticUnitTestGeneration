package cn.attackme.myuploader;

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

public class mainTest {
    @Test
    public void testMain() {
        MyUploaderApplication.main(new String[]{});
    }

    @Test
    public void testMainWithArgs() {
        String[] args = { "arg1", "arg2" };
        assertDoesNotThrow(() -> MyUploaderApplication.main(args));
    }

    @Test
    public void testMainWithNullArgs() {
        String[] args = null;
        assertDoesNotThrow(() -> MyUploaderApplication.main(args));
    }

    @Test
    public void testMainWithNoArgs() {
        String[] args = {};
        assertDoesNotThrow(() -> MyUploaderApplication.main(args));
    }

    @Test
    public void testMainWithException() {
        String[] args = { "arg1" };
        assertThrows(Exception.class, () -> MyUploaderApplication.main(args));
    }   
}