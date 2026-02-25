package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getData_lengthTest {

    @Test
    public void testGetData_length() {
        SysMysqlTable sysMysqlTable = new SysMysqlTable();
        sysMysqlTable.setData_length(1000L);

        Long result = sysMysqlTable.getData_length();

        assertEquals(1000L, result);
    }
}
