package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getFileTypeLengthTest {

    private CreateTableParam createTableParam;

    @BeforeEach
    public void setUp() {
        createTableParam = new CreateTableParam();
    }

    @Test
    public void testGetFileTypeLength() {
        int expectedFileTypeLength = 0;
        int actualFileTypeLength = createTableParam.getFileTypeLength();
        assertEquals(expectedFileTypeLength, actualFileTypeLength);
    }

    @Test
    public void testSetFileTypeLengthPositive() {
        int fileTypeLength = 3;
        createTableParam.setFileTypeLength(fileTypeLength);
        assertEquals(fileTypeLength, createTableParam.getFileTypeLength());
    }

    @Test
    public void testSetFileTypeLengthNegative() {
        int fileTypeLength = -1;
        createTableParam.setFileTypeLength(fileTypeLength);
        assertEquals(fileTypeLength, createTableParam.getFileTypeLength());
    }

    @Test
    public void testSetFileTypeLengthZero() {
        int fileTypeLength = 0;
        createTableParam.setFileTypeLength(fileTypeLength);
        assertEquals(fileTypeLength, createTableParam.getFileTypeLength());
    }

    @Test
    public void testSetFieldTypeNotMatchingFileTypeLength() {
        String fieldType = "varchar(20)";
        int fileTypeLength = 10;
        createTableParam.setFieldType(fieldType);
        createTableParam.setFileTypeLength(fileTypeLength);
        assertEquals(fieldType.length(), createTableParam.getFileTypeLength());
    }

    @Test
    public void testSetFieldTypeMatchingFileTypeLength() {
        String fieldType = "varchar(15)";
        int fileTypeLength = 10;
        createTableParam.setFieldType(fieldType);
        createTableParam.setFileTypeLength(fileTypeLength);
        assertEquals(fileTypeLength, createTableParam.getFileTypeLength());
    }

    @Test
    public void testSetFieldTypeWithoutFileTypeLength() {
        String fieldType = "varchar";
        int fileTypeLength = 10;
        createTableParam.setFieldType(fieldType);
        createTableParam.setFileTypeLength(fileTypeLength);
        assertEquals(fileTypeLength, createTableParam.getFileTypeLength());
    }
}
