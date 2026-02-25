package com.gitee.sunchenbin.mybatis.actable.annotation.impl;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class nameTest {

    private ColumnImpl column;

    @BeforeEach
    void setUp() {
        column = new ColumnImpl();
    }

    @Test
    void testNameDefault() {
        String expected = "";
        String actual = column.name();
        assertEquals(expected, actual);
    }

}
