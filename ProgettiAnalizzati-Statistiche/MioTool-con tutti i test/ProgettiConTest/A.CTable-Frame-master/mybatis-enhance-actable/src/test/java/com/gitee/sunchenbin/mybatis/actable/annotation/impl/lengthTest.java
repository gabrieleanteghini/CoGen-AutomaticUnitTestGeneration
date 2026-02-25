package com.gitee.sunchenbin.mybatis.actable.annotation.impl;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class lengthTest {
    private ColumnImpl columnImpl;
    
    @BeforeEach
    void setUp() {
        columnImpl = new ColumnImpl();
    }
    
    @Test
    void testLengthDefault() {
        int expected = 255;
        int actual = columnImpl.length();
        assertEquals(expected, actual);
    }
}
