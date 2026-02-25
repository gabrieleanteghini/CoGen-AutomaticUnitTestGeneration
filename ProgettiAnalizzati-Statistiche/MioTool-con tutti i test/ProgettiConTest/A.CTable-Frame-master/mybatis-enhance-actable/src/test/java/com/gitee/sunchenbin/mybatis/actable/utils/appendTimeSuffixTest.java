package com.gitee.sunchenbin.mybatis.actable.utils;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.text.SimpleDateFormat;
import java.util.Calendar;

public class appendTimeSuffixTest {

    @Test
    public void testAppendTimeSuffix() {
        String tableName = "table";
        String pattern = "yyyy-MM-dd";

        // Test with valid pattern
        String expected1 = "table_2024-09-12";
        String actual1 = ColumnUtils.appendTimeSuffix(tableName, pattern);
        assertEquals(expected1, actual1);

        // Test with invalid pattern
        assertThrows(RuntimeException.class, () -> {
            ColumnUtils.appendTimeSuffix(tableName, "invalid_pattern");
        });
    }

    @Test
    public void testAppendTimeSuffix_additionalCases() {
        String tableName = "table";
        String pattern = "yy-MMM-dd";

        // Test with valid pattern
        String expected2 = "table_24-set-12";
        String actual2 = ColumnUtils.appendTimeSuffix(tableName, pattern);
        assertEquals(expected2, actual2);

        // Test with empty pattern
        String expected4 = "table_";
        String actual4 = ColumnUtils.appendTimeSuffix(tableName, "");
        assertEquals(expected4, actual4);


    }
}
