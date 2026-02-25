package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setColumn_nameTest {

    private SysMysqlColumns sysMysqlColumns;

    @BeforeEach
    public void setUp() {
        sysMysqlColumns = new SysMysqlColumns();
    }

    @Test
    public void testSetColumn_name() {
        String column_name = "testColumn";
        sysMysqlColumns.setColumn_name(column_name);
        assertEquals(column_name, sysMysqlColumns.getColumn_name());
    }

}
