/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.chatapp;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author User
 */
public class CHATAPPTest {
    
    private CHATAPP app;
    
    public CHATAPPTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
        app = new CHATAPP(); 
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of checkUsername method, of class CHATAPP.
     */
    @Test
    public void testCheckUsername() {
    assertTrue(app.checkUsername("kyl_1"));   // valid
    assertFalse(app.checkUsername("kyle!!!!!!"));   // no underscore
    }

    /**
     * Test of confirmPassword method, of class CHATAPP.
     */
    @Test
    public void testConfirmPassword() {
    assertTrue(app.confirmPassword("Ch&&sec@ke99!"));   // valid
   assertFalse(app.confirmPassword("password"));  // invalid password
    }

    /**
     * Test of confirmPhoneNumber method, of class CHATAPP.
     */
    @Test
    public void testConfirmPhoneNumber() {
            assertTrue(app.confirmPhoneNumber("+27838968976")); // valid
    assertFalse(app.confirmPhoneNumber("08966553"));  // no +27

    }

    /**
     * Test of registerUser method, of class CHATAPP.
     */
    @Test
    public void testRegisterUser() {
     String result1 = app.registerUser("kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertEquals("User successfully registered", result1 );

        String result2 = app.registerUser("kyle1", "Abcdef1!", "08966553");
        assertEquals("Username is not correctly formatted", result2);


    }

    /**
     * Test of loginUser method, of class CHATAPP.
     */
    @Test
    public void testLoginUser() {
   app.registerUser("kyl_1", "Ch&&sec@ke99!", "+27838968976");

        assertTrue(app.loginUser("kyl_1", "Ch&&sec@ke99!"));
        assertFalse(app.loginUser("ab_cd", "Wrong@1"));

    }

    /**
     * Test of returnLoginStatus method, of class CHATAPP.
     */
    @Test
    public void testReturnLoginStatus() {
        assertEquals("A SUCCESSFUL LOGIN", app.returnLoginStatus(true));
    assertEquals("A FAILED LOGIN", app.returnLoginStatus(false));

    }

    /**
     * Test of main method, of class CHATAPP.
     */
    @Test
    public void testMain() {
    }
    
}
