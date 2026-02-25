package com.hisen.bean.response;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getResCodeTest {

    @Test
    void testGetResCode() {
        CommonResponse commonResponse = new CommonResponse();

        // Test case 1: resCode is initialized as 0
        assertEquals(0, commonResponse.getResCode());

        // Test case 2: resCode is set to a positive value
        commonResponse.setResCode(200);
        assertEquals(200, commonResponse.getResCode());

        // Test case 3: resCode is set to a negative value
        commonResponse.setResCode(-1);
        assertEquals(-1, commonResponse.getResCode());
    }
}
