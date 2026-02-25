package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class getFiledUniqueNameTest {

    @Test
    public void testGetFiledUniqueName() {
        CreateTableParam createTableParam = new CreateTableParam();

        // Test case 1
        createTableParam.setFiledUniqueName("TestName");
        assertEquals("TestName", createTableParam.getFiledUniqueName());

        // Test case 2
        createTableParam.setFiledUniqueName("AnotherName");
        assertEquals("AnotherName", createTableParam.getFiledUniqueName());

        // Test case 3
        createTableParam.setFiledUniqueName("");
        assertEquals("", createTableParam.getFiledUniqueName());

        // Test case 4
        createTableParam.setFiledUniqueName(" ");
        assertEquals(" ", createTableParam.getFiledUniqueName());

        // Test case 5
        createTableParam.setFiledUniqueName(null);
        assertNull(createTableParam.getFiledUniqueName());
    }
}
