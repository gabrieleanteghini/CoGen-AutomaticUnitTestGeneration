package cn.attackme.myuploader.utils;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class isUploadedTest {

    @Test
    public void testIsUploaded() {
        boolean actualResult1 = UploadUtils.isUploaded("key1");
        assertFalse(actualResult1);

        UploadUtils.addChunk("key2", 0);
        UploadUtils.addChunk("key2", 1);
        UploadUtils.addChunk("key2", 2);
        boolean actualResult2 = UploadUtils.isUploaded("key2");
        assertFalse(actualResult2);

        UploadUtils.addChunk("key3", 0);
        UploadUtils.addChunk("key3", 1);
        UploadUtils.addChunk("key3", 2);
        boolean actualResult3 = UploadUtils.isUploaded("key3");
        assertTrue(actualResult3);

        UploadUtils.removeKey("key4");
        UploadUtils.addChunk("key4", 0);
        UploadUtils.addChunk("key4", 2);
        boolean actualResult4 = UploadUtils.isUploaded("key4");
        assertFalse(actualResult4);

        boolean actualResult5 = UploadUtils.isUploaded("key5");
        assertFalse(actualResult5);
    }
}
