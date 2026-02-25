package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Date;

import org.junit.jupiter.api.*;

public class getCreate_timeTest {

    @Test
    public void testGetCreate_time() {
        SysMysqlTable sysMysqlTable = new SysMysqlTable();
        sysMysqlTable.setCreate_time(new Date());

        assertNotNull(sysMysqlTable.getCreate_time());
    }
}
