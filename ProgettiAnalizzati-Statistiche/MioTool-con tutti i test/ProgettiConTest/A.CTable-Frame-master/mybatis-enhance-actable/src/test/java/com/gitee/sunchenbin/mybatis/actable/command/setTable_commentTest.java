package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setTable_commentTest {

    @Test
    public void testSetTable_comment() {
        SysMysqlTable sysMysqlTable = new SysMysqlTable();
        String tableComment = "Test Comment";
        sysMysqlTable.setTable_comment(tableComment);
        assertEquals(tableComment, sysMysqlTable.getTable_comment());
    }
}
