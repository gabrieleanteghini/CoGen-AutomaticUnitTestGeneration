package com.gitee.sunchenbin.mybatis.actable.constants;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getDecimalLengthDefaultTest {

    @Test
    public void testGetDecimalLengthDefault() {
        // Test case 1
        MySqlTypeConstant type1 = MySqlTypeConstant.DEFAULT;
        Integer result1 = type1.getDecimalLengthDefault();
        assertNull(result1);

        // Test case 2
        MySqlTypeConstant type2 = MySqlTypeConstant.INT;
        Integer result2 = type2.getDecimalLengthDefault();
        assertNull(result2);

        // Test case 3
        MySqlTypeConstant type3 = MySqlTypeConstant.VARCHAR;
        Integer result3 = type3.getDecimalLengthDefault();
        assertNull(result3);

        // Test case 4
        MySqlTypeConstant type4 = MySqlTypeConstant.DECIMAL;
        Integer result4 = type4.getDecimalLengthDefault();
        assertEquals(2, result4);

        // Test case 5
        MySqlTypeConstant type5 = MySqlTypeConstant.JSON;
        Integer result5 = type5.getDecimalLengthDefault();
        assertNull(result5);

        // Test case 6 - additional test case
        MySqlTypeConstant type6 = MySqlTypeConstant.DOUBLE;
        Integer result6 = type6.getDecimalLengthDefault();
        assertEquals(0, result6);

        // Test case 7 - additional test case
        MySqlTypeConstant type7 = MySqlTypeConstant.FLOAT;
        Integer result7 = type7.getDecimalLengthDefault();
        assertEquals(0, result7);
    }
}
