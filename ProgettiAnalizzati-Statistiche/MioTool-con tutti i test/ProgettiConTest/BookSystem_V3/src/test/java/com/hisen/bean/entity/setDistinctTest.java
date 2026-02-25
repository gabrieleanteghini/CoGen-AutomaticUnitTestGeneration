package com.hisen.bean.entity.zzzz;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.sql.Date;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import com.hisen.bean.entity.UserInfoExample;
import com.hisen.bean.entity.AppointmentExample.Criteria;

public class setDistinctTest {

  @Test
  public void testSetDistinct() {
    UserInfoExample userInfoExample = new UserInfoExample();
    
    userInfoExample.setDistinct(true);
    assertTrue(userInfoExample.distinct);
    
    userInfoExample.setDistinct(false);
    assertFalse(userInfoExample.distinct);
  }
}
