package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import java.util.Date;

public class setCheck_timeTest {

    @Test
    public void testSetCheck_time() {
        // Test case 1
        SysMysqlTable sysMysqlTable = new SysMysqlTable();
        assertNull(sysMysqlTable.getCheck_time());

        Date check_time1 = new Date();
        sysMysqlTable.setCheck_time(check_time1);
        assertEquals(check_time1, sysMysqlTable.getCheck_time());

        // Test case 2
        Date check_time2 = new Date();
        sysMysqlTable.setCheck_time(check_time2);
        assertEquals(check_time2, sysMysqlTable.getCheck_time());

        // Test case 3
        sysMysqlTable.setCheck_time(null);
        assertNull(sysMysqlTable.getCheck_time());
    }
}
