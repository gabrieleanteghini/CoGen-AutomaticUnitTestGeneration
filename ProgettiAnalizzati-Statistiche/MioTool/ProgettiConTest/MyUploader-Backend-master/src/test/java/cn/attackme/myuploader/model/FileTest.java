package cn.attackme.myuploader.model;
import static org.junit.Assert.*;

import java.sql.Date;

import org.junit.Test;
import org.springframework.boot.test.context.SpringBootTest;

public class FileTest {

    @Test
    public void testConstructor() {
        String name = "filename";
        String md5 = "md5hash";
        String path = "/path/to/file";
        Date uploadTime = new Date(0);

        File file = new File(name, md5, path, uploadTime);

        assertEquals(name, file.getName());
        assertEquals(md5, file.getMd5());
        assertEquals(path, file.getPath());
        assertEquals(uploadTime, file.getUploadTime());
    }

}
