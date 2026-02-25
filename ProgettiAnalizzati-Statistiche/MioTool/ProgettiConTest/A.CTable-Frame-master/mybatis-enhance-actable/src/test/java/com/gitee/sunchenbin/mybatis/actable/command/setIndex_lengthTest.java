package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setIndex_lengthTest {

    @Test
    public void testSetIndex_length() {
        SysMysqlTable sysMysqlTable = new SysMysqlTable();
        Long index_length = 10L;
        sysMysqlTable.setIndex_length(index_length);
        assertEquals(index_length, sysMysqlTable.getIndex_length());
    }

}
