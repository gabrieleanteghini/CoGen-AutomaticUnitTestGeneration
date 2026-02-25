package com.hisen.bean.response;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setResMsgTest {

    private CommonResponse commonResponse;

    @Before
    public void setup() {
        commonResponse = new CommonResponse();
    }

    @Test
    public void testSetResMsg() {
        String resMsg = "Test message";
        commonResponse.setResMsg(resMsg);
        assertEquals(resMsg, commonResponse.getResMsg());
    }
}
