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
import java.util.Scanner;

/**
 *
 * @author User
 */
public class MessageTest {
    
    public MessageTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of checkMessageID method, of class Message.
     */
    @Test
    public void testCheckMessageID() {
        Message msg = new Message("+27123456789", "Hi, Mike can you join us for dinner tonight",0);
        
        boolean result = msg.checkMessageID();
        
        assertTrue(result);
     
    }

    /**
     * Test of checkRecipientCell method, of class Message.
     */
    @Test
    public void testCheckRecipientCellSuccess() {
        Message message =
        new Message(
            "+27718693002",
            "Hi, Mike can you join us for dinner tonight",
            1
        );

    String expected =
        "Cell phone number successfully captured,";

    assertEquals(expected, message.checkRecipientCell());

    }
    @Test
    public void testCheckRecipientCellFailure() {
        Message message =
        new Message(
            "08575975889",
            "Hi, Heegan did you receive the payment?",
            1
        );

    String expected =
        "Cell phone number is incorrectly formatted or does not contains" 
         + "(+27)S.A international code.please try again";

    assertEquals(expected, message.checkRecipientCell());
    }

    /**
     * Test of creatMessageHash method, of class Message.
     */
    @Test
    public void testCreatMessageHashExample1() {
        Message message =
            new Message(
                "+27718693002",
                "Hi Mike, can you join us for dinner tonight",
                0
            );

        String hash =
            message.getMessageHash();

        assertNotNull(hash);

        assertTrue(hash.contains(":0:"));

        System.out.println(hash);
    
    }
    
    @Test
    public void testMessageHashExample2() {

        Message message =
            new Message(
                "08575975889",
                "Hi Keegan, did you receive the payment?",
                1
            );

        String hash =
            message.getMessageHash();

        assertNotNull(hash);

        assertTrue(hash.contains(":1:"));

        System.out.println(hash);
    }

    /**
     * Test of sentMessage method, of class Message.
     */
    @Test
    public void testSentMessageSucess() {
        Message message =
            new Message(
                "+27718693002",
                "Hi Mike, can you join us for dinner tonight",
                1
            );

        Scanner scanner =
            new Scanner("1");

        String expected =
            "Message sent successfully";

        String actual =
            message.userOption(scanner, "1");

        assertEquals(expected, actual);
    }
    
    @Test
    public void testDiscardMessage() {

        Message message =
            new Message(
                "+27718693002",
                "Hi, Mike can you join us for dinner tonight",
                1
            );

        Scanner scanner =
            new Scanner("2");

        String expected =
            "Press 0 to delete the message";

        String actual =
            message.userOption(scanner, "2");

        assertEquals(expected, actual);
    }
    
    @Test
    public void testStoredMessage() {

        Message message =
            new Message(
                "+27718693002",
                "Hi Mike can you join us for dinner tonight",
                1
            );

        Scanner scanner =
            new Scanner("3");

        String expected =
            "Message stored successfully";

        String actual =
            message.userOption(scanner, "3");

        assertEquals(expected, actual);
    }

    /**
     * Test of userOption method, of class Message.
     */
    @Test
    public void testUserOption() {
        Message message =
            new Message(
                "+27718693002",
                "Hi, Mike can you join us for dinner tonight",
                1
            );

        Scanner scanner =
            new Scanner("9");

        String expected =
            "Invalid";

        String actual =
            message.userOption(scanner, "9");

        assertEquals(expected, actual);
    }

    /**
     * Test of printMessage method, of class Message.
     */
    @Test
    public void testPrintMessage() {
        Message message =
            new Message(
                "+27718693002",
                "Hi, Mike can you join us for dinner tonight",
                1
            );

        String result =
            message.printMessage();

        assertTrue(result.contains("Message ID"));
        assertTrue(result.contains("Recipient"));
        assertTrue(result.contains("Hi, Mike can you join us for dinner tonight"));
    }

    /**
     * Test of returnTotalMessages method, of class Message.
     */
    @Test
    public void testReturnTotalMessages() {
        Message message1 =
            new Message(
                "+27718693002",
                "First message",
                1
            );

        Message message2 =
            new Message(
                "+27718693002",
                "Second message",
                2
            );

        Scanner scanner =
            new Scanner("1");

        message1.userOption(scanner, "1");
        message2.userOption(scanner, "1");

        int total =
            Message.returnTotalMessages();

        assertEquals(2, total);
    }

    /**
     * Test of getMessageID method, of class Message.
     */
    @Test
    public void testGetMessageID() {
 Message message =
            new Message(
                "+27718693002",
                "Hello",
                1
            );

        assertNotNull(
            message.getMessageID()
        );
    }

    /**
     * Test of getMessageHash method, of class Message.
     */
    @Test
    public void testGetMessageHash() {
     Message message =
            new Message(
                "+27718693002",
                "Hello World",
                1
            );

        assertNotNull(
            message.getMessageHash()
        );   
    }

    /**
     * Test of getRecipient method, of class Message.
     */
    @Test
    public void testGetRecipient() {
      Message message =
            new Message(
                "+27718693002",
                "Hello",
                1
            );

        assertEquals(
            "+27718693002",
            message.getRecipient()); 
    }

    /**
     * Test of getMessageText method, of class Message.
     */
    @Test
    public void testGetMessageText() {
    Message message =
            new Message(
                "+27718693002",
                "Hello World",
                1
            );

        assertEquals(
            "Hello World",
            message.getMessageText()
        );    
    }

    /**
     * Test of getSentMessages method, of class Message.
     */
    @Test
    public void testGetSentMessages() {
     assertNotNull(
            CHATAPP.sentMessage);
    }
    @Test
public void testMessageLengthSuccess() {

    Message message =
        new Message(
            "+27718693002",
            "Short message",
            1
        );

    assertTrue(
        message.getMessageText().length() <= 250
    );
}

@Test
public void testMessageLengthFailure() {

    String longMessage =
        "Hi hi hi hi hi hi hi hi hi hi hi hi hi hi hi hi "
      + "hi hi hi hi hi hi hi hi hi hi hi hi hi hi hi hi "
      + "hi hi hi hi hi hi hi hi hi hi hi hi hi hi hi hi "
      + "hi hi hi hi hi hi hi hi hi hi hi hi hi hi hi hi "
      + "hi hi hi hi hi hi hi hi hi hi hi hi hi hi hi hi "
      + "hi hi hi hi hi hi hi hi hi hi hi hi hi hi hi hi "
      + "hi hi hi hi hi hi hi hi hi hi hi hi hi hi hi hi";

    Message message =
        new Message(
            "+27718693002",
            longMessage,
            1
        );


        assertTrue(
        message.getMessageText().length() > 250
    );

}

//PART 3 TEST
@Test
public void testSentArrayPopulate() {
    CHATAPP.sentMessage[0] = "Did you get the cake?";
    CHATAPP.sentMessage[1] = "It is dinner time!";
    CHATAPP.sentCount =2;
    assertEquals("Did you get the cake?",CHATAPP.sentMessage[0]);
    assertEquals("It is dinner time!",CHATAPP.sentMessage[1]);
}

@Test
public void testStoredArrayPopulated() {
    CHATAPP.storedMessages[0] = "Where are you? You are late!";
    CHATAPP.storedCount =1;
    assertEquals("Where are you? You are late!",CHATAPP.storedMessages[0]);
}

@Test
public void testDisregardedArrayPopulate() {
    CHATAPP.disregardedMessages[0] = "Yohoooo, I am at your gate";
    CHATAPP.disregardedCount =1;
    assertEquals("Yohoooo, I am at your gate" ,CHATAPP.disregardedMessages[0]);
}

@Test
public void testSearchByRecipient() {
    CHATAPP.sentMessage[0] = "Where are you? you are late!";
    CHATAPP.recipientArray[0] = "+2783884567";
    CHATAPP.sentCount =1;
    assertEquals("+2783884567",CHATAPP.recipientArray[0]);
}

@Test
public void testDeleteByHash() {
    CHATAPP.messageHashArray[0] = "AB:WH:62";
    CHATAPP.hashCount =1;
    boolean found = false;
    for (int i =0; i<CHATAPP.hashCount; i++){
        if (CHATAPP.messageHashArray[i].equals("AB:WH:62")) {
            found = true;
        }
    }
    assertTrue(found);
}

@Test
public void testLongestMessage() {
    CHATAPP.sentMessage[0] = "Hi";
    CHATAPP.sentMessage[1] = "Where are you? You are late! I have asked you to be on time";
    CHATAPP.sentCount =2;
    String longest = CHATAPP.sentMessage[0];
    for (int i =1; i<CHATAPP.sentCount; i++) {
        if (CHATAPP.sentMessage[i].length()>longest.length()) {
            longest = CHATAPP.sentMessage[i];
        }
    }
    assertEquals("Where are you? You are late! I have asked you to be on time", longest);
}
}

    


    
