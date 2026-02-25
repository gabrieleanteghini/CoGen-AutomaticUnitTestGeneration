package com.gitee.sunchenbin.mybatis.actable.constants;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getLengthCountTest {

    @Test
    public void testGetLengthCount() {
        assertEquals(null, MySqlTypeConstant.DEFAULT.getLengthCount());
        assertEquals(1, MySqlTypeConstant.INT.getLengthCount());
        assertEquals(1, MySqlTypeConstant.VARCHAR.getLengthCount());
        assertEquals(1, MySqlTypeConstant.BINARY.getLengthCount());
        assertEquals(1, MySqlTypeConstant.CHAR.getLengthCount());
        assertEquals(1, MySqlTypeConstant.BIGINT.getLengthCount());
        assertEquals(1, MySqlTypeConstant.BIT.getLengthCount());
        assertEquals(1, MySqlTypeConstant.TINYINT.getLengthCount());
        assertEquals(1, MySqlTypeConstant.SMALLINT.getLengthCount());
        assertEquals(1, MySqlTypeConstant.MEDIUMINT.getLengthCount());
        assertEquals(2, MySqlTypeConstant.DECIMAL.getLengthCount());
        assertEquals(2, MySqlTypeConstant.DOUBLE.getLengthCount());
        assertEquals(0, MySqlTypeConstant.TEXT.getLengthCount());
        assertEquals(0, MySqlTypeConstant.MEDIUMTEXT.getLengthCount());
        assertEquals(0, MySqlTypeConstant.LONGTEXT.getLengthCount());
        assertEquals(0, MySqlTypeConstant.DATETIME.getLengthCount());
        assertEquals(0, MySqlTypeConstant.TIMESTAMP.getLengthCount());
        assertEquals(0, MySqlTypeConstant.DATE.getLengthCount());
        assertEquals(0, MySqlTypeConstant.TIME.getLengthCount());
        assertEquals(2, MySqlTypeConstant.FLOAT.getLengthCount());
        assertEquals(0, MySqlTypeConstant.YEAR.getLengthCount());
        assertEquals(0, MySqlTypeConstant.BLOB.getLengthCount());
        assertEquals(0, MySqlTypeConstant.LONGBLOB.getLengthCount());
        assertEquals(0, MySqlTypeConstant.MEDIUMBLOB.getLengthCount());
        assertEquals(0, MySqlTypeConstant.TINYTEXT.getLengthCount());
        assertEquals(0, MySqlTypeConstant.TINYBLOB.getLengthCount());
        assertEquals(0, MySqlTypeConstant.JSON.getLengthCount());
        assertEquals(0, MySqlTypeConstant.TEXT.getLengthCount());
        assertEquals(0, MySqlTypeConstant.MEDIUMTEXT.getLengthCount());
        assertEquals(0, MySqlTypeConstant.LONGTEXT.getLengthCount());
        assertEquals(0, MySqlTypeConstant.DATETIME.getLengthCount());
        assertEquals(0, MySqlTypeConstant.TIMESTAMP.getLengthCount());
        assertEquals(0, MySqlTypeConstant.DATE.getLengthCount());
        assertEquals(0, MySqlTypeConstant.TIME.getLengthCount());
        assertEquals(0, MySqlTypeConstant.YEAR.getLengthCount());
        assertEquals(0, MySqlTypeConstant.BLOB.getLengthCount());
        assertEquals(0, MySqlTypeConstant.LONGBLOB.getLengthCount());
        assertEquals(0, MySqlTypeConstant.MEDIUMBLOB.getLengthCount());
        assertEquals(0, MySqlTypeConstant.TINYTEXT.getLengthCount());
        assertEquals(0, MySqlTypeConstant.TINYBLOB.getLengthCount());
        assertEquals(0, MySqlTypeConstant.JSON.getLengthCount());
    }
}
