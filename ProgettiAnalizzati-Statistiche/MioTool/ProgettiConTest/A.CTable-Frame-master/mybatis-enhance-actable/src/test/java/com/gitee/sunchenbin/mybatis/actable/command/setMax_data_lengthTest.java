package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setMax_data_lengthTest {
    private SysMysqlTable sysMysqlTable;

    @BeforeEach
    public void setUp() {
        sysMysqlTable = new SysMysqlTable();
    }

    @Test
    public void testSetMax_data_length() {
        // Arrange
        Long max_data_length = 100L;

        // Act
        sysMysqlTable.setMax_data_length(max_data_length);

        // Assert
        assertEquals(max_data_length, sysMysqlTable.getMax_data_length());
    }
}
