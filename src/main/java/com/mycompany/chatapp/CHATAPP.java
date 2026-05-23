/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.chatapp;

/**
 *
 * @author User
 */
import java.util.ArrayList;
import java.util.Scanner;

public class CHATAPP {
    
    // ✅ GLOBAL VARIABLES (scope)
    private ArrayList<String> usernames = new ArrayList<>();
    private ArrayList<String> passwords = new ArrayList<>();
    private ArrayList<String> phoneNumbers = new ArrayList<>();

    private int userCount = 0; // extra variable for scope


    //BOOLEAN:checkUserName
    //username must consist of underscore("_")
    //AND no more than five chacters  
    public boolean checkUsername(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    
//confirm your password
//your password must have at least eight character long
//consist of capital letter from [A-Z]
//contains a number from[0-9]
//contains speacial character E.G[!@#$]
    public boolean confirmPassword(String password) {
        return password != null &&
               password.length() >= 8 &&
               password.matches(".*[A-Z].*") &&
               password.matches(".*[0-9].*") &&
               password.matches(".*[!@#$].*");
    }
    
    //confirm your phoneNumber
//your phoneNumber must have S.A INTERNATIONAL CODE E.G[+27]
    public boolean confirmPhoneNumber(String phoneNumber) {
        return phoneNumber.matches("^\\+27\\d{9}$");
    }


    //string registerUser
    public String registerUser(String username, String password, String phoneNumber) {
        if (username == null || !checkUsername(username)) {
            return "Username is not correctly formatted";
        } 
        else if (!confirmPassword(password)) {
            return "The password does not meet the complexity requirements";
        } 
        
       else if (!confirmPhoneNumber(phoneNumber)) {
           return "PhoneNumber is incorrectly formatted. ";
       }
        else {
            usernames.add(username);
            passwords.add(password);
            phoneNumbers.add(phoneNumber);

            userCount++;     
            return "User successfully registered";
        }
    }

    //BOOLEAN loginUser
//verify the login details
    public boolean loginUser(String username, String password) {
        for (int i = 0; i < usernames.size(); i++) {

            if (username.equals(usernames.get(i)) &&
                password.equals(passwords.get(i))) {
                return true;
            }
        }

    return false;
    }


    //String returnLoginStatus
    public String returnLoginStatus(boolean loginUser) {
        return loginUser ? "A SUCCESSFUL LOGIN" : "A FAILED LOGIN";
    }

public static void main(String[] args) {
CHATAPP app = new CHATAPP();
        
Scanner input = new Scanner(System.in);

 
        // --- Registration ---
        System.out.println("=== REGISTRATION ===");

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();
        
        System.out.print("Enter your phone number E.G +27632368156: ");
        String phoneNumber = input.nextLine();

        String registrationMessage = app.registerUser(username, password, phoneNumber);
        System.out.println(registrationMessage);

        // If registration failed, stop program
        while (!registrationMessage.equals("User successfully registered")) {
            System.out.println("Try again");

            input.close();
            return;
        }



// --- Login ---
        System.out.println("\n=== LOGIN ===");

        System.out.print("Enter username: ");
        String loginUsername = input.nextLine();

        System.out.print("Enter password: ");
        String loginPassword = input.nextLine();

        boolean loginResult = app.loginUser(loginUsername, loginPassword);

        System.out.println(app.returnLoginStatus(loginResult));
       
        /*PART 2 START HERE
        THE PROGRAM WILL ONLY RUN IF YOUR LOGIN WORKED
        */
        if (loginResult == true) {
            System.out.println("\n---WELCOME TO QUICKCHAT---");
         
            //ask the user how many messages they would like to send
            System.out.println("How many messages would you like to send? ");
            int numMessages;
            numMessages = Integer.parseInt(input.nextLine());
            
            int messageCount = 0;
            boolean exit = false;
            
            while (exit == false){
                
                System.out.println("\n----MENU----");
                System.out.println("1.Send Messages ");
                System.out.println("2.Show Recently Sent Messages ");
                System.out.println("3.Quit ");
                
                System.out.println("Choose options: ");
                String selection;
                selection = input.nextLine();
                
                switch (selection) {
                 //IN CASE 1 WE WILL CHECK IF THE MESSAGES ARE SEND OR NOT
                    case "1":
                     if (messageCount >= numMessages) {
                      System.out.println("All your messages have been sent ");
                      
                     } else { 
                       //YOU MAY CONTINUE SENDING YOUR MESSAGES
                       for (messageCount = 0; messageCount < numMessages; messageCount++) {
                           
                       System.out.println("\nMessage" + (messageCount + 1));
                       String recipient;
                       
                       while (true) {
                         
                      System.out.println("Enter your recipient number: ");
                      recipient = input.nextLine();
                      
                      Message checkMessage = new Message(recipient,"test",messageCount + 1);
                      String outPut;
                      outPut = checkMessage.checkRecipientCell();
                      System.out.println(outPut);
                      
                      if (outPut.contains("successfully")) {
                        break;
                      }
                       }
                       
                       /*Get message text
                       Your message text must at least have maximum 250 characters in length
                       */
                       String messageText;
                       
                       while (true) {
                        
                       System.out.println("Enter your message: ");
                       messageText = input.nextLine();
                       if (messageText.length() <=250) {
                         System.out.println("Message ready to send ");
                         break;
                         
                       } else {
                           int over;
                           over = messageText.length()-250;
                           
                           System.out.println("Message too long by " + over + "Characters ");
                       }
                       }
                    //CREATING MESSAGE OBJECT
                    Message message = new Message(recipient,messageText,messageCount + 1);
                    
                    //showing hash
                    System.out.println("Message Hash: " + message.getMessageHash());
                    
                    //send message
                    String sendResult;
                    sendResult = message.sentMessage(input);
                    System.out.println(sendResult);
                    
                    if (sendResult.equals("Message successfully sent.")) {
                        System.out.println("\nMessage Details ");
                        System.out.println(message.printMessage());
                       
                    }
                    //Deleted message
                    else if (sendResult.contains("delete")) {
                        System.out.println("Message discarded ");
                    }
                    
                       }
                    //show summary
                    System.out.println("\n---SUMMARY--- ");
                    for (String m: Message.getSentMessages()) {
                        System.out.println(m);
                    }
                    System.out.println("Total messages sent: " + Message.returnTotalMessages());
                     }
                     
                     break;
                     
                    case "2":
                    System.out.println("Coming soon ");
                    break;
                    
                    case "3":
                    exit = true;
                    System.out.println("Goodbye");
                    break;
                    
                    default:
                    System.out.println("Invalid option ");
                     }
                }
            } else {
                    System.out.println("Login failed.Restart your program ");
                    }
            
            input.close();
                     }
}


