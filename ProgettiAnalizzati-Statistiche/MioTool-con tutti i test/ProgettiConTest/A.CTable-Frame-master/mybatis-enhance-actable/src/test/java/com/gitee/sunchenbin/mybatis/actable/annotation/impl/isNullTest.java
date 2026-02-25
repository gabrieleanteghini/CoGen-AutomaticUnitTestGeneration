package com.gitee.sunchenbin.mybatis.actable.annotation.impl;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class isNullTest {
    
    @Test
    void isNull_ReturnsTrue() {
        ColumnImpl column = new ColumnImpl();
        boolean result = column.isNull();
        
        assertTrue(result);
    }
    
}
