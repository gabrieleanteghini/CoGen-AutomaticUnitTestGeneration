package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getColumn_nameTest {

    @Test
    public void testGetColumn_name() {
        SysMysqlColumns sysMysqlColumns = new SysMysqlColumns();
        sysMysqlColumns.setColumn_name("column1");
        assertEquals("column1", sysMysqlColumns.getColumn_name());
    }
}
