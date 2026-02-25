package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setCollation_nameTest {

    private SysMysqlColumns sysMysqlColumns;

    @BeforeEach
    public void setUp() {
        sysMysqlColumns = new SysMysqlColumns();
    }

    @Test
    public void testSetCollation_name() {
        String collation_name = "test_collation_name";
        sysMysqlColumns.setCollation_name(collation_name);
        assertEquals(collation_name, sysMysqlColumns.getCollation_name());
    }

}
