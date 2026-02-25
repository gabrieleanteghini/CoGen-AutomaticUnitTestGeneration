package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.util.Date;
public class setUpdate_timeTest {
    
    private SysMysqlTable table;
    
    @BeforeEach
    public void setUp() {
        table = new SysMysqlTable();
    }
    
    @Test
    public void testSetUpdate_time() {
        // Set a date
        Date expectedDate = new Date();
        table.setUpdate_time(expectedDate);
        
        // Verify that the date is set correctly
        Date actualDate = table.getUpdate_time();
        assertEquals(expectedDate, actualDate);
        
        // Set a different date
        Date newDate = new Date();
        table.setUpdate_time(newDate);
        
        // Verify that the date is updated correctly
        actualDate = table.getUpdate_time();
        assertEquals(newDate, actualDate);
    }
    
}
