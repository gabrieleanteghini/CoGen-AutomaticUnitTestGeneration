package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getExtraTest {

    @Test
    public void testGetExtra() {
        // Arrange
        SysMysqlColumns sysMysqlColumns = new SysMysqlColumns();
        sysMysqlColumns.setExtra("auto_increment");
        
        // Act
        String result = sysMysqlColumns.getExtra();
        
        // Assert
        assertEquals("auto_increment", result);
    }
}
