package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setPrivilegesTest {

    private SysMysqlColumns sysMysqlColumns;

    @BeforeEach
    public void setUp() {
        sysMysqlColumns = new SysMysqlColumns();
    }

    @Test
    public void testSetPrivileges() {
        String privileges = "test privileges";
        sysMysqlColumns.setPrivileges(privileges);
        assertEquals(privileges, sysMysqlColumns.getPrivileges());
    }

    @Test
    public void testSetPrivilegesWithNull() {
        String privileges = null;
        sysMysqlColumns.setPrivileges(privileges);
        assertNull(sysMysqlColumns.getPrivileges());
    }

    @Test
    public void testSetPrivilegesWithEmptyString() {
        String privileges = "";
        sysMysqlColumns.setPrivileges(privileges);
        assertEquals(privileges, sysMysqlColumns.getPrivileges());
    }

    @Test
    public void testSetPrivilegesWithValidPrivileges() {
        String privileges = "valid privileges";
        sysMysqlColumns.setPrivileges(privileges);
        assertEquals(privileges, sysMysqlColumns.getPrivileges());
    }
}
