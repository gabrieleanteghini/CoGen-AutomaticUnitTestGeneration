package com.hisen.bean.response;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setResCodeTest {

    private CommonResponse commonResponse;

    @Before
    public void setUp() {
        commonResponse = new CommonResponse();
    }

    @Test
    public void testSetResCode() {
        int resCode = 200;
        commonResponse.setResCode(resCode);

        assertEquals(resCode, commonResponse.getResCode());
    }
}
