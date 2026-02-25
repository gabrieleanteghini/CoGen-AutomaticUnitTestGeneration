package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import java.util.Date;

public class setCreate_timeTest {

    @Test
    public void testSetCreate_time() {
        SysMysqlTable sysMysqlTable = new SysMysqlTable();
        assertNull(sysMysqlTable.getCreate_time()); // Initial value should be null

        // Set create_time
        Date createTime = new Date();
        sysMysqlTable.setCreate_time(createTime);

        assertEquals(createTime, sysMysqlTable.getCreate_time()); // Value should be set correctly
    }
}
