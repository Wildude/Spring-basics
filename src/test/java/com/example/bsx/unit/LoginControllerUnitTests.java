package com.example.bsx.unit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.BDDMockito.*;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.Model;

import com.example.bsx.controller.LoginController;
import com.example.bsx.model.LoginProcessor;

@ExtendWith (MockitoExtension.class)
public class LoginControllerUnitTests {
    // create a mock for model object
    @Mock
    private Model model;
    // create a mock for LoginProcessor object
    @Mock
    private LoginProcessor loginProcessor;
    // inject the mocks to the tested object
    @InjectMocks
    private LoginController loginController;
    //
    // test method
    @Test
    @DisplayName
    (
        "Test what happens " +
        "when login credentials " +
        "are correct"
    )
    public void loginPostLoginSucceedsTest() {
        // 1. assumption
        //
        // mock loginProcessor
        // so it returns true for login()
        given(loginProcessor.login())
        .willReturn(true);
        //
        // 2. execution
        //
        String result = 
        loginController.loginPost(
            "username", "password", model
        );
        //
        // 3. validation
        //
        // verify the tested method's return value
        assertEquals("login.html", result);
        //
        // make sure model.addAttribute() is called
        // with the correct message
        verify(model).addAttribute("message", "You are now Logged in!");
        //
        // test ended
    }
    @Test
    @DisplayName
    (
        "Test what happens " +
        "When login credentials are wrong"
    )
    public void loginPostLoginFailsTest() {
        // 1. assumption
        //
        // mock loginProcessor.login()
        // to return false
        given(loginProcessor.login())
        .willReturn(false);
        //
        // 2. execution
        //
        String result =
        loginController.loginPost(
            "username", "password", model
        );
        // 
        // verify the return value of
        // the tested method
        assertEquals("login.html", result);
        //
        // 3. validation
        //
        // check if model.addAttribute()
        // is called with the right parameters
        verify(model)
        .addAttribute("message", "Login failed!");
        //
        // test ends
    }

}
