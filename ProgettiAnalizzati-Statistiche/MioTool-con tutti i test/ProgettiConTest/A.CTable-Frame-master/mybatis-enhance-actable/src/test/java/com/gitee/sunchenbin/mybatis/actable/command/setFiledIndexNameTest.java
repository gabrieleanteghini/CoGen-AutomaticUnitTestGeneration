package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setFiledIndexNameTest {

    @Test
    public void testSetFiledIndexName() {
        CreateTableParam createTableParam = new CreateTableParam();
        String filedIndexName = "test_index";
        createTableParam.setFiledIndexName(filedIndexName);
        
        assertEquals(filedIndexName, createTableParam.getFiledIndexName());
    }
}
