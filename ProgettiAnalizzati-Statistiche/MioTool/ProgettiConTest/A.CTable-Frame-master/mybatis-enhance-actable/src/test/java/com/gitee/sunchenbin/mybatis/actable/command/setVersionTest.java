package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setVersionTest {

    private SysMysqlTable sysMysqlTable;

    @BeforeEach
    public void setUp() {
        sysMysqlTable = new SysMysqlTable();
    }

    @Test
    public void testSetVersion() {
        Long version = 1L;
        sysMysqlTable.setVersion(version);
        assertEquals(version, sysMysqlTable.getVersion());
    }

}
