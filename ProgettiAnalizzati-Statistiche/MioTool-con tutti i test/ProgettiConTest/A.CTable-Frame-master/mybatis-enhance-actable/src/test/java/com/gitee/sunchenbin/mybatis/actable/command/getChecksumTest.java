package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class getChecksumTest {

    @Test
    public void testGetChecksum() {
        SysMysqlTable sysMysqlTable = new SysMysqlTable();
        Long expectedChecksum = 12345L;
        sysMysqlTable.setChecksum(expectedChecksum);
        Long actualChecksum = sysMysqlTable.getChecksum();
        assertEquals(expectedChecksum, actualChecksum);
    }
}
