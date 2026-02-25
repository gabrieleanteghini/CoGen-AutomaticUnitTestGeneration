package com.gitee.sunchenbin.mybatis.actable.constants;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getPatternTest {

    private DateTimeFormatConstant dateTimeFormatConstant;

    @BeforeEach
    public void setUp() {
        dateTimeFormatConstant = new DateTimeFormatConstant("yyyyMMddHHmmss");
    }

    @Test
    public void testGetPattern() {
        String pattern = dateTimeFormatConstant.getPattern();
        assertEquals("yyyyMMddHHmmss", pattern);
    }
}
