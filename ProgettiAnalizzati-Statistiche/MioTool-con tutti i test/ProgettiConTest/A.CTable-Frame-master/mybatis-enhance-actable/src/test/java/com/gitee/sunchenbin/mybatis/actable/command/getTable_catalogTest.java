package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getTable_catalogTest {

    @Test
    public void testGetTable_catalog() {
        // Given
        SysMysqlTable sysMysqlTable = new SysMysqlTable();
        String expectedTable_catalog = "tableCatalog";

        // When
        sysMysqlTable.setTable_catalog(expectedTable_catalog);
        String actualTable_catalog = sysMysqlTable.getTable_catalog();

        // Then
        assertEquals(expectedTable_catalog, actualTable_catalog);
    }
}
