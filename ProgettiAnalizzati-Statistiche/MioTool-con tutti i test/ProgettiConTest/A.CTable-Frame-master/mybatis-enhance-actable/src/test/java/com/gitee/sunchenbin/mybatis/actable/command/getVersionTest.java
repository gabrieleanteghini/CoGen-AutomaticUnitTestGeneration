package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getVersionTest {

    @Test
    public void testGetVersion() {
        SysMysqlTable sysMysqlTable = new SysMysqlTable();
        sysMysqlTable.setVersion(1L);
        Long expected = 1L;
        Long actual = sysMysqlTable.getVersion();
        assertEquals(expected, actual);
    }
}
