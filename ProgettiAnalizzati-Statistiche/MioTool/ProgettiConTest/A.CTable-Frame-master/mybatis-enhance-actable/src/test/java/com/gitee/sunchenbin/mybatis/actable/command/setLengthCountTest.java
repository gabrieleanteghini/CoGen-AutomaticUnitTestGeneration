package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setLengthCountTest {
    
    private MySqlTypeAndLength mySqlTypeAndLength;
    
    @BeforeEach
    public void setUp() {
        mySqlTypeAndLength = new MySqlTypeAndLength();
    }
    
    @Test
    public void testSetLengthCount() {
        Integer lengthCount = 10;
        mySqlTypeAndLength.setLengthCount(lengthCount);
        assertEquals(lengthCount, mySqlTypeAndLength.getLengthCount());
    }
}
