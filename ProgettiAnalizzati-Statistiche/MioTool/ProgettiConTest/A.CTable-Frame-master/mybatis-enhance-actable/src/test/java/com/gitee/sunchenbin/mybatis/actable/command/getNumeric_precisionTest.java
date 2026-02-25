package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getNumeric_precisionTest {

    @Test
    public void testGetNumeric_precision() {
        SysMysqlColumns sysMysqlColumns = new SysMysqlColumns();
        sysMysqlColumns.setNumeric_precision("10");

        String result = sysMysqlColumns.getNumeric_precision();

        assertEquals("10", result);
    }
}
