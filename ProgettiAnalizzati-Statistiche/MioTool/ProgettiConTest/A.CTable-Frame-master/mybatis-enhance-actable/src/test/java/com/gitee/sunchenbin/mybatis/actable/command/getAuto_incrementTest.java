package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getAuto_incrementTest {

    @Test
    public void testGetAuto_increment() {
        SysMysqlTable sysMysqlTable = new SysMysqlTable();
        sysMysqlTable.setAuto_increment(100L);
        assertEquals(100L, sysMysqlTable.getAuto_increment());
    }
}
