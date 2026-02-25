package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andGenderNotEqualToTest {

   private UserInfoExample instance;
   private Criteria criteria;
   
   @Before
   public void setUp() {
      instance = new UserInfoExample();
      criteria = new Criteria();
   }

   @Test
   public void testAndGenderNotEqualTo() {
      Integer value = 1;

      Criteria result = instance.andGenderNotEqualTo(value);

      assertNotNull(result);
      assertEquals("gender <>", criteria.getCriterion());
      assertEquals(value, criteria.getValue());
      assertEquals("gender", criteria.getProperty());
   }
   
   private static class Criteria {
      private String criterion;
      private Integer value;
      private String property;
      
      public void addCriterion(String criterion, Integer value, String property) {
         this.criterion = criterion;
         this.value = value;
         this.property = property;
      }

      public String getCriterion() {
         return criterion;
      }

      public Integer getValue() {
         return value;
      }

      public String getProperty() {
         return property;
      }
   }
}
