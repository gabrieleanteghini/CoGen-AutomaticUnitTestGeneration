package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setFileTypeLengthTest {

    @Test
    public void testSetFileTypeLength() {
        CreateTableParam param = new CreateTableParam();
        
        // Test with positive value
        int fileTypeLength = 2;
        param.setFileTypeLength(fileTypeLength);
        assertEquals(fileTypeLength, param.getFileTypeLength());
        
        // Test with zero value
        fileTypeLength = 0;
        param.setFileTypeLength(fileTypeLength);
        assertEquals(fileTypeLength, param.getFileTypeLength());
        
        // Test with negative value
        fileTypeLength = -3;
        param.setFileTypeLength(fileTypeLength);
        assertEquals(fileTypeLength, param.getFileTypeLength());
    }
}
