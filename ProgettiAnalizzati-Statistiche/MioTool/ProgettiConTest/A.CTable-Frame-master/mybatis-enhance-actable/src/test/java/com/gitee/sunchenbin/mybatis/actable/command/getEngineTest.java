package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class getEngineTest {

    @Test
    public void testGetEngine() {
        SysMysqlTable sysMysqlTable = new SysMysqlTable();
        sysMysqlTable.setEngine("InnoDB");
        assertEquals("InnoDB", sysMysqlTable.getEngine());
    }
}
