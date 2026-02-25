package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setCreate_optionsTest {
  
  private SysMysqlTable sysMysqlTable;

  @BeforeEach
  public void setUp() {
    sysMysqlTable = new SysMysqlTable();
  }

  @Test
  public void testSetCreate_options() {
    String createOptions = "exampleCreateOptions";
    sysMysqlTable.setCreate_options(createOptions);
    
    assertEquals(createOptions, sysMysqlTable.getCreate_options());
  }
}
