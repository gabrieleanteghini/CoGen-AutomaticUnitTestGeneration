package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getColumn_typeTest {

    @Test
    public void testGetColumn_type() {
        // Initialize the object
        SysMysqlColumns sysMysqlColumns = new SysMysqlColumns();
        
        // Set the expected value
        String expected = "varchar(100)";
        sysMysqlColumns.setColumn_type(expected);
        
        // Get the actual value
        String actual = sysMysqlColumns.getColumn_type();
        
        // Compare the expected and actual values
        assertEquals(expected, actual);
    }

}
