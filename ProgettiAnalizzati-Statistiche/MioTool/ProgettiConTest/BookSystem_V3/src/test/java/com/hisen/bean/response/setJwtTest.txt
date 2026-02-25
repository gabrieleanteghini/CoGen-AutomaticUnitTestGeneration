package com.hisen.bean.response;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class setJwtTest {

    @Test
    void setJwt() {
        // Given
        UserLoginResponse response = new UserLoginResponse();
        String jwt = "test-jwt";

        // When
        response.setJwt(jwt);

        // Then
        assertEquals(jwt, response.getJwt());
    }
}
