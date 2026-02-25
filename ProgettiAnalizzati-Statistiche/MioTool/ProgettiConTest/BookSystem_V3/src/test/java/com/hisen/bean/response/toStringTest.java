package com.hisen.bean.response;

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

import com.hisen.bean.entity.Appointment;
import com.hisen.bean.entity.AppointmentExample.Criteria;

public class toStringTest {

    @Test
    public void testToString() {
        UserLoginResponse response = new UserLoginResponse();
        response.setName("John");
        response.setUserState(1);
        response.setUserType(2);
        response.setJwt("abc123");

        String expected = "UserLoginResponse{" +
            "name='John', " +
            "userState=1, " +
            "userType=2, " +
            "jwt='abc123'}";
        String actual = response.toString();

        assertEquals(expected, actual);
    }
}
