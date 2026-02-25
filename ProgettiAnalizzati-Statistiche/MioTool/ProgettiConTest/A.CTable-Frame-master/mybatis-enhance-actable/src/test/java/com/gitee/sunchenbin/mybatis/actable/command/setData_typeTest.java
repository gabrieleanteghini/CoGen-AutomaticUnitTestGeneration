package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setData_typeTest {
  
  private SysMysqlColumns sysMysqlColumns;
  
  @BeforeEach
  public void setUp() {
    sysMysqlColumns = new SysMysqlColumns();
  }
  
  @Test
  public void testSetData_type() {
    String data_type = "VARCHAR";
    sysMysqlColumns.setData_type(data_type);
    assertEquals(data_type, sysMysqlColumns.getData_type());
  }
  
}
