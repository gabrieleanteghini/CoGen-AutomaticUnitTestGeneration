package cn.attackme.myuploader.controller;

import static org.junit.Assert.*;

import org.junit.Test;
import org.springframework.boot.test.context.SpringBootTest;

public class uploadTest {

    private QuickUploadController quickUploadController;
    private FileServiceMock fileServiceMock;

    @BeforeEach
    void setUp() {
        quickUploadController = new QuickUploadController();
        fileServiceMock = new FileServiceMock();
        quickUploadController.setFileService(fileServiceMock);
    }

    @Test
    void testUpload() {
        String validMd5 = "validMd5";
        String invalidMd5 = "invalidMd5";
        String emptyMd5 = "";

        // Test with empty md5
        boolean resultEmpty = quickUploadController.upload(emptyMd5);
        assertFalse(resultEmpty);
        assertTrue(fileServiceMock.isCheckMd5Called());

        // Test with null md5
        boolean resultNull = quickUploadController.upload(null);
        assertFalse(resultNull);
        assertTrue(fileServiceMock.isCheckMd5Called());

        // Test with valid md5
        boolean resultValid = quickUploadController.upload(validMd5);
        assertTrue(resultValid);
        assertTrue(fileServiceMock.isCheckMd5Called());
        assertTrue(fileServiceMock.getLastCheckedMd5().equals(validMd5));

        // Test with invalid md5
        boolean resultInvalid = quickUploadController.upload(invalidMd5);
        assertFalse(resultInvalid);
        assertTrue(fileServiceMock.isCheckMd5Called());
        assertTrue(fileServiceMock.getLastCheckedMd5().equals(invalidMd5));
    }

    // Mock FileService implementation
public class uploadTest {
        private boolean checkMd5Called;
        private String lastCheckedMd5;

        @Override
        public boolean checkMd5(String md5) {
            checkMd5Called = true;
            lastCheckedMd5 = md5;
            // Simulate behavior of the original implementation
            return md5.equals("validMd5");
        }

        public boolean isCheckMd5Called() {
            return checkMd5Called;
        }

        public String getLastCheckedMd5() {
            return lastCheckedMd5;
        }
    }
}
