package com.gitee.sunchenbin.mybatis.actable.constants;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class setPatternTest {
    private DateTimeFormatConstant dateTimeFormatConstant;

    @BeforeEach
    public void setup() {
        dateTimeFormatConstant = new DateTimeFormatConstant("yyyy-MM-dd");
    }

    @Test
    public void testSetPattern() {
        assertEquals("yyyy-MM-dd", dateTimeFormatConstant.getPattern());
        dateTimeFormatConstant.setPattern("yyyy/MM/dd");
        assertEquals("yyyy/MM/dd", dateTimeFormatConstant.getPattern());
    }
}
