package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getNumeric_scaleTest {

    @Test
    public void testGetNumericScale() {
        SysMysqlColumns sysMysqlColumns = new SysMysqlColumns();
        sysMysqlColumns.setNumeric_scale("5");
        assertEquals("5", sysMysqlColumns.getNumeric_scale());
    }

    @Test
    public void testGetNumericScale_Null() {
        SysMysqlColumns sysMysqlColumns = new SysMysqlColumns();
        assertNull(sysMysqlColumns.getNumeric_scale());
    }
}
