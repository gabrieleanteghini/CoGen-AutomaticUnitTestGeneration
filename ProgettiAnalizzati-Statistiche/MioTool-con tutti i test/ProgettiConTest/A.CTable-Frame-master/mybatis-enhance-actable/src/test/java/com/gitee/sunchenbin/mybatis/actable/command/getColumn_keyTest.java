package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getColumn_keyTest {

    @Test
    public void testGetColumnKey() {
        SysMysqlColumns sysMysqlColumns = new SysMysqlColumns();
        sysMysqlColumns.setColumn_key("PRI");
        String result = sysMysqlColumns.getColumn_key();
        assertEquals("PRI", result);
    }

}
