package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getAvg_row_lengthTest {

    @Test
    public void testGetAvg_row_length() {
        SysMysqlTable sysMysqlTable = new SysMysqlTable();
        sysMysqlTable.setAvg_row_length(100L);
        assertEquals(100L, sysMysqlTable.getAvg_row_length());
    }
}
