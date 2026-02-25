package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setRecordsTotalTest {

    private PageResultCommand<Object> pageResultCommand;

    @BeforeEach
    public void setUp() {
        pageResultCommand = new PageResultCommand<>();
    }

    @Test
    public void testSetRecordsTotal() {
        Integer recordsTotal = 10;
        pageResultCommand.setRecordsTotal(recordsTotal);
        assertEquals(recordsTotal, pageResultCommand.getRecordsTotal());
    }

    @Test
    public void testSetRecordsTotalWithNull() {
        pageResultCommand.setRecordsTotal(null);
        assertNull(pageResultCommand.getRecordsTotal());
    }

    @Test
    public void testSetRecordsTotalMultipleTimes() {
        Integer recordsTotal1 = 5;
        Integer recordsTotal2 = 8;
        
        pageResultCommand.setRecordsTotal(recordsTotal1);
        assertEquals(recordsTotal1, pageResultCommand.getRecordsTotal());
        
        pageResultCommand.setRecordsTotal(recordsTotal2);
        assertEquals(recordsTotal2, pageResultCommand.getRecordsTotal());
    }
}
