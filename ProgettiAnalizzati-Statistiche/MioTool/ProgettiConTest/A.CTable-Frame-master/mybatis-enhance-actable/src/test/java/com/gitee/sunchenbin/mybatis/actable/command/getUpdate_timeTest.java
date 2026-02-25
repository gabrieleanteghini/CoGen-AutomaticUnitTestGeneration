package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.util.Date;

public class getUpdate_timeTest {

    @Test
    public void testGetUpdate_time() {
        SysMysqlTable sysMysqlTable = new SysMysqlTable();
        assertNull(sysMysqlTable.getUpdate_time());
        
        Date updateTime = new Date();
        sysMysqlTable.setUpdate_time(updateTime);
        assertEquals(updateTime, sysMysqlTable.getUpdate_time());
    }

}
