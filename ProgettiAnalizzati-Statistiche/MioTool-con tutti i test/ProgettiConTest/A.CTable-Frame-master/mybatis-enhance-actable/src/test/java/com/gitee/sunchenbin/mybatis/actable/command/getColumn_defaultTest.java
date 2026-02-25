package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getColumn_defaultTest {

    @Test
    public void testGetColumn_default() {
        SysMysqlColumns sysMysqlColumns = new SysMysqlColumns();
        assertNull(sysMysqlColumns.getColumn_default());
    }

}
