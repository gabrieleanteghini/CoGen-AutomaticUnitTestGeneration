package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setColumn_keyTest {

    @Test
    public void testSetColumn_key() {
        SysMysqlColumns sysMysqlColumns = new SysMysqlColumns();
        sysMysqlColumns.setColumn_key("PRI");

        assertEquals("PRI", sysMysqlColumns.getColumn_key());
    }

}
