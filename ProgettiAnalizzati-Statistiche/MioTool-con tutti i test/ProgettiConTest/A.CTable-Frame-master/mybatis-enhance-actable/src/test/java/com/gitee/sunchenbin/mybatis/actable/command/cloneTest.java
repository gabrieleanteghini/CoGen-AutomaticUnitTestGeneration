package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

public class cloneTest {

    @Test
    void testClone() {
        CreateTableParam originalParam = new CreateTableParam();
        originalParam.setFieldName("fieldName");
        originalParam.setFieldType("fieldType");
        originalParam.setFieldLength(10);
        originalParam.setFieldDecimalLength(2);
        originalParam.setFieldIsNull(true);
        originalParam.setFieldIsKey(true);
        originalParam.setFieldIsAutoIncrement(true);
        originalParam.setFieldDefaultValue("defaultValue");
        originalParam.setFieldDefaultValueNative(true);
        originalParam.setFileTypeLength(1);
        originalParam.setFieldIsUnique(true);
        originalParam.setFiledIndexName("indexName");
        originalParam.setFiledIndexValue(Arrays.asList("value1", "value2"));
        originalParam.setFiledUniqueName("uniqueName");
        originalParam.setFiledUniqueValue(Arrays.asList("value1", "value2"));
        originalParam.setFieldComment("fieldComment");
        originalParam.setIgnoreUpdate(true);

        CreateTableParam clonedParam = originalParam.clone();

        assertNotSame(originalParam, clonedParam);

        assertEquals(originalParam.getFieldName(), clonedParam.getFieldName());
        assertEquals(originalParam.getFieldType(), clonedParam.getFieldType());
        assertEquals(originalParam.getFieldLength(), clonedParam.getFieldLength());
        assertEquals(originalParam.getFieldDecimalLength(), clonedParam.getFieldDecimalLength());
        assertEquals(originalParam.isFieldIsNull(), clonedParam.isFieldIsNull());
        assertEquals(originalParam.isFieldIsKey(), clonedParam.isFieldIsKey());
        assertEquals(originalParam.isFieldIsAutoIncrement(), clonedParam.isFieldIsAutoIncrement());
        assertEquals(originalParam.getFieldDefaultValue(), clonedParam.getFieldDefaultValue());
        assertEquals(originalParam.isFieldDefaultValueNative(), clonedParam.isFieldDefaultValueNative());
        assertEquals(originalParam.getFileTypeLength(), clonedParam.getFileTypeLength());
        assertEquals(originalParam.isFieldIsUnique(), clonedParam.isFieldIsUnique());
        assertEquals(originalParam.getFiledIndexName(), clonedParam.getFiledIndexName());
        assertEquals(originalParam.getFiledIndexValue(), clonedParam.getFiledIndexValue());
        assertEquals(originalParam.getFiledUniqueName(), clonedParam.getFiledUniqueName());
        assertEquals(originalParam.getFiledUniqueValue(), clonedParam.getFiledUniqueValue());
        assertEquals(originalParam.getFieldComment(), clonedParam.getFieldComment());
        assertEquals(originalParam.getIgnoreUpdate(), clonedParam.getIgnoreUpdate());
    }

    @Test
    void testCloneNotNull() {
        CreateTableParam originalParam = new CreateTableParam();
        CreateTableParam clonedParam = originalParam.clone();
        assertNotNull(clonedParam);
    }

    @Test
    void testCloneSameValues() {
        CreateTableParam originalParam = new CreateTableParam();
        originalParam.setFieldName("fieldName");
        originalParam.setFieldType("fieldType");
        originalParam.setFieldLength(10);

        CreateTableParam clonedParam = originalParam.clone();

        assertEquals(originalParam.getFieldName(), clonedParam.getFieldName());
        assertEquals(originalParam.getFieldType(), clonedParam.getFieldType());
        assertEquals(originalParam.getFieldLength(), clonedParam.getFieldLength());
    }

    @Test
    void testCloneIgnoreUpdate() {
        CreateTableParam originalParam = new CreateTableParam();
        originalParam.setIgnoreUpdate(true);

        CreateTableParam clonedParam = originalParam.clone();

        assertEquals(originalParam.getIgnoreUpdate(), clonedParam.getIgnoreUpdate());
    }
}
