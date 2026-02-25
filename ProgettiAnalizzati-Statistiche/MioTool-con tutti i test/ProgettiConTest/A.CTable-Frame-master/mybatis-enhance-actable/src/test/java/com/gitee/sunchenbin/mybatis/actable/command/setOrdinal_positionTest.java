package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setOrdinal_positionTest {

    @Test
    public void testSetOrdinal_position() {
        SysMysqlColumns sysMysqlColumns = new SysMysqlColumns();
        sysMysqlColumns.setOrdinal_position("1");
        assertEquals("1", sysMysqlColumns.getOrdinal_position());
    }
}
