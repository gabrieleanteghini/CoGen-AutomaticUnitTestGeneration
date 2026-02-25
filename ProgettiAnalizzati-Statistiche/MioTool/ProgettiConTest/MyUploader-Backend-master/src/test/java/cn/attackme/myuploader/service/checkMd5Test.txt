package cn.attackme.myuploader.service;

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

import java.io.IOException;
import java.util.Date;

@SpringBootTest
public class checkMd5Test {

    @Autowired
    private FileService fileService;

    @Autowired
    private FileDao fileDao;

    @BeforeEach
    public void setUp() {
        fileService = new FileService();
    }

    @Test
    public void testCheckMd5() {
        String existingMd5 = "existing_md5";
        assertFalse(fileService.checkMd5(existingMd5));
        String nonExistingMd5 = "non_existing_md5";
        assertTrue(fileService.checkMd5(nonExistingMd5));

        assertFalse(fileService.checkMd5(null));

        assertFalse(fileService.checkMd5(""));

        String existingMd5InDatabase = "existing_md5_in_database";
        assertFalse(fileService.checkMd5(existingMd5InDatabase));

        String nonExistingMd5InDatabase = "non_existing_md5_in_database";
        assertTrue(fileService.checkMd5(nonExistingMd5InDatabase));
    }

    @Test
    public void testUpload() throws IOException {
        String name = "file_name";
        String md5 = "md5_value";
        MultipartFile file = null; // Provide a sample MultipartFile
        String path = UploadConfig.path + UploadUtils.generateFileName();
        FileUtils.write(path, file.getInputStream());
        fileDao.save(new File(name, md5, path, new Date()));
    }

    @Test
    public void testUploadWithBlock() throws IOException {
        String name = "file_name";
        String md5 = "md5_value";
        Long size = null; // Provide a sample size
        Integer chunks = null; // Provide a sample number of chunks
        Integer chunk = null; // Provide a sample chunk number
        MultipartFile file = null; // Provide a sample MultipartFile
        String fileName = UploadUtils.getFileName(md5, chunks);
        FileUtils.writeWithBlok(UploadConfig.path + fileName, size, file.getInputStream(), file.getSize(), chunks, chunk);
        UploadUtils.addChunk(md5, chunk);
        if (UploadUtils.isUploaded(md5)) {
            UploadUtils.removeKey(md5);
            fileDao.save(new File(name, md5, UploadConfig.path + fileName, new Date()));
        }
    }

}
