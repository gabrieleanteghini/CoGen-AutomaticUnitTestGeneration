package cn.attackme.myuploader.utils;

import org.junit.Test;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public class writeWithBlokTest {

    @Test
    public void testWriteWithBlok() throws IOException {
        String target = "testFile";
        Long targetSize = 100L;
        Long srcSize = 50L;
        Integer chunks = 2;
        Integer chunk = 1;

        byte[] data = "test data".getBytes();
        InputStream src = new ByteArrayInputStream(data);

        FileUtils.writeWithBlok(target, targetSize, src, srcSize, chunks, chunk);

        // Verify that the file was written correctly
        // TODO: Add your verification code here
    }

    @Test
    public void testWriteWithBlok_ForSingleChunk() throws IOException {
        String target = "testFile";
        Long targetSize = 100L;
        Long srcSize = 50L;
        Integer chunks = 1;
        Integer chunk = 0;

        byte[] data = "test data".getBytes();
        InputStream src = new ByteArrayInputStream(data);

        FileUtils.writeWithBlok(target, targetSize, src, srcSize, chunks, chunk);

        // TODO: Add verification code to assert that the file was written correctly
    }

    @Test
    public void testWriteWithBlok_ForLastChunk() throws IOException {
        String target = "testFile";
        Long targetSize = 100L;
        Long srcSize = 30L;
        Integer chunks = 5;
        Integer chunk = 4;

        byte[] data = "test data".getBytes();
        InputStream src = new ByteArrayInputStream(data);

        FileUtils.writeWithBlok(target, targetSize, src, srcSize, chunks, chunk);

        // TODO: Add verification code to assert that the file was written correctly
    }

    @Test
    public void testWriteWithBlok_ForMiddleChunks() throws IOException {
        String target = "testFile";
        Long targetSize = 100L;
        Long srcSize = 20L;
        Integer chunks = 5;
        Integer chunk = 2;

        byte[] data = "test data".getBytes();
        InputStream src = new ByteArrayInputStream(data);

        FileUtils.writeWithBlok(target, targetSize, src, srcSize, chunks, chunk);

        // TODO: Add verification code to assert that the file was written correctly
    }
}
