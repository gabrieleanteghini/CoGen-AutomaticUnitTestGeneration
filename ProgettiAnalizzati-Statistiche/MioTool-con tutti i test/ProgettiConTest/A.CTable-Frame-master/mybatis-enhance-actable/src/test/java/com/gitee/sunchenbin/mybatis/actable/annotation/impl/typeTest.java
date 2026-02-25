package com.gitee.sunchenbin.mybatis.actable.annotation.impl;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import com.gitee.sunchenbin.mybatis.actable.constants.MySqlTypeConstant;

public class typeTest {

    @Test
    public void testType() {
        ColumnImpl column = new ColumnImpl();
        MySqlTypeConstant result = column.type();
        assertEquals(MySqlTypeConstant.DEFAULT, result);
    }
}
