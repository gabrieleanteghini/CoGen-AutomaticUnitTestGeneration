package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class getData_freeTest {

    @Test
    public void testGetData_free() {
        SysMysqlTable table = new SysMysqlTable();
        Long expectedDataFree = 1000L;
        table.setData_free(expectedDataFree);
        Long actualDataFree = table.getData_free();
        assertEquals(expectedDataFree, actualDataFree);
    }

}
