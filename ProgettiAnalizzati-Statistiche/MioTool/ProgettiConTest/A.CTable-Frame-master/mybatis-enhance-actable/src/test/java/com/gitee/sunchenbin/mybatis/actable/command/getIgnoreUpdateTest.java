package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getIgnoreUpdateTest {

    @Test
    public void testGetIgnoreUpdate() {
        // Create an instance of the CreateTableParam class
        CreateTableParam createTableParam = new CreateTableParam();

        // Set the ignoreUpdate field to true
        createTableParam.setIgnoreUpdate(true);

        // Call the getIgnoreUpdate() method and assert that it returns true
        assertTrue(createTableParam.getIgnoreUpdate());
    }
}
