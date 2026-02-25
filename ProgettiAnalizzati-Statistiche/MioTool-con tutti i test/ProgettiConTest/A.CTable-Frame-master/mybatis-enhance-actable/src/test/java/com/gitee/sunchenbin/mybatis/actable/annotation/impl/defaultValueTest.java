package com.gitee.sunchenbin.mybatis.actable.annotation.impl;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import com.gitee.sunchenbin.mybatis.actable.utils.ColumnUtils;

public class defaultValueTest {

    @Test
    public void testDefaultValue() {
        ColumnImpl column = new ColumnImpl();
        String defaultValue = column.defaultValue();
        assertEquals(ColumnUtils.DEFAULTVALUE, defaultValue);
    }
}
