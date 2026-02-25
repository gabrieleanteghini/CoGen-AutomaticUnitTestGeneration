package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Date;

import org.junit.jupiter.api.Test;

public class getCheck_timeTest {

    @Test
    public void testGetCheck_time() {
        SysMysqlTable sysMysqlTable = new SysMysqlTable();
        Date expectedCheckTime = new Date();
        sysMysqlTable.setCheck_time(expectedCheckTime);
        
        Date actualCheckTime = sysMysqlTable.getCheck_time();
        
        assertEquals(expectedCheckTime, actualCheckTime);
    }
}
