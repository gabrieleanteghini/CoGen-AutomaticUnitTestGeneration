package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getLengthCountTest {
    private MySqlTypeAndLength mySqlTypeAndLength;

    @BeforeEach
    void setUp() {
        mySqlTypeAndLength = new MySqlTypeAndLength();
    }

    @Test
    void testGetLengthCount() {
        // Test case 1: lengthCount is null
        assertNull(mySqlTypeAndLength.getLengthCount());

        // Test case 2: lengthCount is not null
        Integer lengthCount = 5;
        mySqlTypeAndLength.setLengthCount(lengthCount);
        assertEquals(lengthCount, mySqlTypeAndLength.getLengthCount());
    }
}
