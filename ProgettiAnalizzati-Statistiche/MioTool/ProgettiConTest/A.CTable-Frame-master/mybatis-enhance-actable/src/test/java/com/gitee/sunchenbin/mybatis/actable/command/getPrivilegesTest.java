package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getPrivilegesTest {

    @Test
    public void testGetPrivileges() {
        SysMysqlColumns sysMysqlColumns = new SysMysqlColumns();
        sysMysqlColumns.setPrivileges("privileges");

        String result = sysMysqlColumns.getPrivileges();

        assertEquals("privileges", result);
    }
}
