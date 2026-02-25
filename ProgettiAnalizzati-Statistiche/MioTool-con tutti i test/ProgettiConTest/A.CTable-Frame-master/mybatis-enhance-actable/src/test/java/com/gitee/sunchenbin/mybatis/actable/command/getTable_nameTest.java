package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getTable_nameTest {

    @Test
    public void testGetTable_name() {
        SysMysqlTable sysMysqlTable = new SysMysqlTable();
        String expected = "TestTable";
        sysMysqlTable.setTable_name(expected);
        String actual = sysMysqlTable.getTable_name();
        assertEquals(expected, actual);
    }
}
