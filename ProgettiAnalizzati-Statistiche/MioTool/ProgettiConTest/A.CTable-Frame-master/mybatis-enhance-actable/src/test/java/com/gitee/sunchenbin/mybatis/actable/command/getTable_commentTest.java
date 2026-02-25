package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getTable_commentTest {

    @Test
    public void testGetTable_comment() {
        // Given
        SysMysqlTable sysMysqlTable = new SysMysqlTable();
        String expectedComment = "Test comment";
        sysMysqlTable.setTable_comment(expectedComment);
        
        // When
        String actualComment = sysMysqlTable.getTable_comment();
        
        // Then
        assertEquals(expectedComment, actualComment);
    }
    
}
