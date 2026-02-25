package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getColumn_commentTest {

    @Test
    public void testGetColumn_comment() {
        // Create an instance of SysMysqlColumns
        SysMysqlColumns columns = new SysMysqlColumns();

        // Set the expected value for column_comment
        String expectedValue = "This is a test column comment";
        columns.setColumn_comment(expectedValue);

        // Get the actual value using the getColumn_comment() method
        String actualValue = columns.getColumn_comment();

        // Assert that the actual value matches the expected value
        assertEquals(expectedValue, actualValue);
    }

}
