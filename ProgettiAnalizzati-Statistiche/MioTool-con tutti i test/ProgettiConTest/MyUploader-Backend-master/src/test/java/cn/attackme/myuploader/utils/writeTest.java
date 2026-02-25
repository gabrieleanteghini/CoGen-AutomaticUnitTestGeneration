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
import static org.junit.Assert.assertTrue;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

public class writeTest {

    @Test
    public void testWrite() throws IOException {
        // Create a temporary file for testing
        File file = File.createTempFile("test", ".txt");
        file.deleteOnExit();

        // Prepare test data
        String expected = "Hello, world!";
        InputStream inputStream = new ByteArrayInputStream(expected.getBytes());

        // Call the write method
        FileUtils.write(file.getAbsolutePath(), inputStream);

        // Read the content of the file
        String actual = new String(Files.readAllBytes(file.toPath()));

        // Assert the content of the file
        assertEquals(expected, actual);
    }

    @Test
    public void testWriteWithEmptyInputStream() throws IOException {
        // Create a temporary file for testing
        File file = File.createTempFile("test", ".txt");
        file.deleteOnExit();

        // Prepare an empty input stream
        InputStream emptyStream = new ByteArrayInputStream(new byte[0]);

        // Call the write method
        FileUtils.write(file.getAbsolutePath(), emptyStream);

        // Read the content of the file
        String actual = new String(Files.readAllBytes(file.toPath()));

        // Assert that the file is empty
        assertEquals("", actual);
    }

    @Test
    public void testWriteWithLargeInputStream() throws IOException {
        // Create a temporary file path for testing
        String filePath = "path/to/large_file.txt";

        // Prepare test data with large content
        StringBuilder expectedBuilder = new StringBuilder();
        for (int i = 0; i < 1000000; i++) {
            expectedBuilder.append("Hello, world!");
        }
        String expected = expectedBuilder.toString();
        InputStream inputStream = new ByteArrayInputStream(expected.getBytes());

        // Call the write method
        FileUtils.write(filePath, inputStream);

        // Read the content of the file
        String actual = new String(Files.readAllBytes(Paths.get(filePath)));

        // Assert the content of the file
        assertEquals(expected, actual);
    }
}
