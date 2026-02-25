package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setCharacter_set_nameTest {
  
  @Test
  public void testSetCharacter_set_name() {
    SysMysqlColumns columns = new SysMysqlColumns();
    String character_set_name = "UTF-8";
    columns.setCharacter_set_name(character_set_name);
    
    String result = columns.getCharacter_set_name();
    assertEquals(character_set_name, result);
  }
  
  @Test
  public void testSetCharacter_set_name_NullValue() {
    SysMysqlColumns columns = new SysMysqlColumns();
    String character_set_name = null;
    columns.setCharacter_set_name(character_set_name);
    
    String result = columns.getCharacter_set_name();
    assertNull(result);
  }
  
  @Test
  public void testSetCharacter_set_name_EmptyValue() {
    SysMysqlColumns columns = new SysMysqlColumns();
    String character_set_name = "";
    columns.setCharacter_set_name(character_set_name);
    
    String result = columns.getCharacter_set_name();
    assertEquals(character_set_name, result);
  }
  
  @Test
  public void testSetCharacter_set_name_SpecialCharactersValue() {
    SysMysqlColumns columns = new SysMysqlColumns();
    String character_set_name = "UTF-8 ñç";
    columns.setCharacter_set_name(character_set_name);
    
    String result = columns.getCharacter_set_name();
    assertEquals(character_set_name, result);
  }
  
}
