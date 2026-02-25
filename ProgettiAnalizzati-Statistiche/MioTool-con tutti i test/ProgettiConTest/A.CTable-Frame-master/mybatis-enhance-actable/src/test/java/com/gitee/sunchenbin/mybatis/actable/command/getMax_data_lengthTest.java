package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getMax_data_lengthTest {

    @Test
    public void testGetMax_data_length() {
        SysMysqlTable sysMysqlTable = new SysMysqlTable();
        sysMysqlTable.setMax_data_length(100L);
        assertEquals(100L, sysMysqlTable.getMax_data_length());
    }

}
