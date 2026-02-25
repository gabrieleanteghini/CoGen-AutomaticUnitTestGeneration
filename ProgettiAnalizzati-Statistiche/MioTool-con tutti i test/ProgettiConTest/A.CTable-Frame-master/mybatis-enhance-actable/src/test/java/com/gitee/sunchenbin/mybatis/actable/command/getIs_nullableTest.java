package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getIs_nullableTest {

    @Test
    public void testGetIs_nullable() {
        // Create an instance of the SysMysqlColumns class
        SysMysqlColumns sysMysqlColumns = new SysMysqlColumns();

        // Set the expected value for the is_nullable field
        String expectedValue = "test value";
        sysMysqlColumns.setIs_nullable(expectedValue);

        // Get the actual value using the getIs_nullable method
        String actualValue = sysMysqlColumns.getIs_nullable();

        // Assert that the actual value matches the expected value
        assertEquals(expectedValue, actualValue);
    }

}
