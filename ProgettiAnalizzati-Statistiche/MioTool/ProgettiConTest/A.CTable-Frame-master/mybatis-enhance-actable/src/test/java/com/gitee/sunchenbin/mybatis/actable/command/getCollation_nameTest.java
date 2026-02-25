package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getCollation_nameTest {
  
  @Test
  public void testGetCollation_name() {
    // Arrange
    SysMysqlColumns sysMysqlColumns = new SysMysqlColumns();
    
    // Act
    sysMysqlColumns.setCollation_name("utf8_general_ci");
    String collationName = sysMysqlColumns.getCollation_name();
    
    // Assert
    assertEquals("utf8_general_ci", collationName);
  }
}
