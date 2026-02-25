package com.gitee.sunchenbin.mybatis.actable.constants;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getLengthDefaultTest {

    @Test
    public void testGetLengthDefault() {
        assertEquals(null, MySqlTypeConstant.DEFAULT.getLengthDefault());
        assertEquals(11, MySqlTypeConstant.INT.getLengthDefault());
        assertEquals(255, MySqlTypeConstant.VARCHAR.getLengthDefault());
        assertEquals(1, MySqlTypeConstant.BINARY.getLengthDefault());
        assertEquals(255, MySqlTypeConstant.CHAR.getLengthDefault());
        assertEquals(20, MySqlTypeConstant.BIGINT.getLengthDefault());
        assertEquals(1, MySqlTypeConstant.BIT.getLengthDefault());
        assertEquals(4, MySqlTypeConstant.TINYINT.getLengthDefault());
        assertEquals(6, MySqlTypeConstant.SMALLINT.getLengthDefault());
        assertEquals(9, MySqlTypeConstant.MEDIUMINT.getLengthDefault());
        assertEquals(10, MySqlTypeConstant.DECIMAL.getLengthDefault());
        assertEquals(10, MySqlTypeConstant.DOUBLE.getLengthDefault());
        assertEquals(null, MySqlTypeConstant.TEXT.getLengthDefault());
        assertEquals(null, MySqlTypeConstant.MEDIUMTEXT.getLengthDefault());
        assertEquals(null, MySqlTypeConstant.LONGTEXT.getLengthDefault());
        assertEquals(null, MySqlTypeConstant.DATETIME.getLengthDefault());
        assertEquals(null, MySqlTypeConstant.TIMESTAMP.getLengthDefault());
        assertEquals(null, MySqlTypeConstant.DATE.getLengthDefault());
        assertEquals(null, MySqlTypeConstant.TIME.getLengthDefault());
        assertEquals(10, MySqlTypeConstant.FLOAT.getLengthDefault());
        assertEquals(null, MySqlTypeConstant.YEAR.getLengthDefault());
        assertEquals(null, MySqlTypeConstant.BLOB.getLengthDefault());
        assertEquals(null, MySqlTypeConstant.LONGBLOB.getLengthDefault());
        assertEquals(null, MySqlTypeConstant.MEDIUMBLOB.getLengthDefault());
        assertEquals(null, MySqlTypeConstant.TINYTEXT.getLengthDefault());
        assertEquals(null, MySqlTypeConstant.TINYBLOB.getLengthDefault());
        assertEquals(null, MySqlTypeConstant.JSON.getLengthDefault());
    }
}
