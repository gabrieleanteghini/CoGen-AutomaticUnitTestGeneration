package com.hisen.bean.entity;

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

import com.hisen.bean.entity.AppointmentExample.Criteria;
import com.hisen.bean.entity.AppointmentExample.Criterion;

public class CriterionTest {
    
    @Test
    public void testCriterionConditionValueSecondValue() {
        Criterion criterion = new Criterion("test", 123, 456);
        
        assertEquals("test", criterion.getCondition());
        assertEquals(123, criterion.getValue());
        assertEquals(456, criterion.getSecondValue());
        assertNull(criterion.getValue());
    }
    
    @Test
    public void testCriterionConditionValueSecondValueThirdValue() {
        Criterion criterion = new Criterion("test", 123, 456, 789);
        
        assertEquals("test", criterion.getCondition());
        assertEquals(123, criterion.getValue());
        assertEquals(456, criterion.getSecondValue());
        assertEquals(789, criterion.getValue());
    }

    @Test
    public void testCriterionConditionNullValues() {
        Criterion criterion = new Criterion("test", null, null);
        
        assertEquals("test", criterion.getCondition());
        assertNull(criterion.getValue());
        assertNull(criterion.getSecondValue());
        assertNull(criterion.getValue());
    }

    @Test
    public void testCriterionConditionOnlySecondAndThirdValues() {
        Criterion criterion = new Criterion("test", null, 456, 789);
        
        assertEquals("test", criterion.getCondition());
        assertNull(criterion.getValue());
        assertEquals(456, criterion.getSecondValue());
        assertEquals(789, criterion.getValue());
    }
}
