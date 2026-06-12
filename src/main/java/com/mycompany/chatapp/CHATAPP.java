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
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;

public class CHATAPP {
    
    // ✅ GLOBAL VARIABLES (scope)
    private ArrayList<String> usernames = new ArrayList<>();
    private ArrayList<String> passwords = new ArrayList<>();
    private ArrayList<String> phoneNumbers = new ArrayList<>();

    private int userCount = 0; // extra variable for scope
    
    //PART 3 ARRAYS 
    public static String[] sentMessage = new String[100];
    public static String[] disregardedMessages = new String[100];
    public static String[] storedMessages = new String[100];
    public static String[] messageHashArray = new String[100];
    public static String[] messageIDArray = new String[100];
    public static String[] recipientArray = new String[100];

    public static int sentCount = 0;
    public static int disregardedCount = 0;
    public static int storedCount = 0;
    public static int hashCount = 0;
    public static int idCount = 0;
    
    Scanner input = new Scanner(System.in);
    
    // PART 3 METHOD 1
    
    public static void displayLongestMessage() {
       
        if (sentCount == 0) {
            System.out.println("NO message sent yet.");
            return;
        }
        String longestMessage = sentMessage[0];
        
        for (int i =1; i< sentCount; i++) {
            
            if (sentMessage[i].length() >longestMessage.length()) {
                longestMessage = sentMessage[i];
            }
        }
        System.out.println("Longest message:" + longestMessage);
    }
    
    //PART 3 METHOD2: DISPLAY INFORMATION OF THE LONGEST MESSAGE
      public static void displayLongestMessageInformation() {
          
          if (sentCount ==0) {
              System.out.println("NO message sent yet.");
              return;
          }
          int longestIndex =0;
          
          for (int i =1; i<sentCount; i++) {
              
              if (sentMessage[i].length() > sentMessage[longestIndex].length()) {
                  longestIndex = i;
              }
          }
          System.out.println("Longest Message:" + sentMessage[longestIndex]);
          System.out.print("Message Hash:" + messageHashArray[longestIndex]);
      }
      
      //PART 3 METHOD3 : dISPLAY REPORT
      public static void displayReport() {
          
          if (sentCount ==0) {
              System.out.println("N0 Message available.");
              return;
          }
          System.out.println("\n===MESSAGE REPORT===");
          
          for (int i=0; i<sentCount; i++) {
              
              System.out.println("Message Number:" + (i+1));
              System.out.println("Message :" + sentMessage[i]);
              System.out.println("Message Hash:" + CHATAPP.messageHashArray[i]);
              System.out.println("====================");
          }
      }
      
      public static void readStoredMessagesFromJson() {
          
          try { BufferedReader reader = new BufferedReader(new FileReader("messages.json"));
          
          String line;
          System.out.println("\n---STORED MESSAGES FROM FILE---");
          
          while ((line = reader.readLine()) !=null) {
              line = line.trim();
              if (line.equals("{") || line.equals("}")) {
                  continue;
              }
              if(!line.isEmpty()) {
                  line = line.replace("\"","");
                  line = line.replace(",","");
                  
                  System.out.println(line);
              }
          }
          reader.close();
          System.out.println("-----------------------------------");
          }
          catch (FileNotFoundException e) {
              System.out.println("NO STORED MESSAGES FILE FOUND");
          }
          catch (IOException e) {
              System.out.println("ERROR READING FILE");
          }
      }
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
                System.out.println("4.Stored Messages");
                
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
                        
                        if (sendResult.equals("Message successfully sent.")) {
                             //STORE IN ARRAY PART3
                             sentMessage[sentCount] = message.getMessageText();
                             messageIDArray[idCount] = message.getMessageID();
                             messageHashArray[hashCount] = message.getMessageHash();
                             recipientArray[sentCount] = message.getRecipient();
                             sentCount++;
                             idCount++;
                             hashCount++;
                        }
                       
                    }
                    //Deleted message
                    else if (sendResult.contains("delete")) {
                        System.out.println("Message discarded ");
                    }
                    
                       }
                    //show summary
                    System.out.println("\n---SUMMARY--- ");
                    for (int i = 0;i<sentCount; i++) {
                        System.out.println(sentMessage[i]);
                    }
                    System.out.println("Total messages sent: " + Message.returnTotalMessages());
                     }
                     
                     break;
                     
                    case "2":
                    System.out.println("Recently sent messages: Coming soon ");
                    break;
                    
                    case "3":
                    exit = true;
                    System.out.println("Goodbye");
                    break;
                    
                    case "4":
                       boolean backToMenu = false;
                       while(!backToMenu) {
                         System.out.println("\n===Stored Message Menu===");
                         System.out.println("a) Display recipient of stored messages");
                         System.out.println("b) Display longest Message");
                         System.out.println("c) Search by message ID");
                         System.out.println("d) Search by recipient");
                         System.out.println("e) Delete message by Hash");
                         System.out.println("f) Display full report");
                         System.out.println("g) Read stored messages from file");
                         System.out.println("0) BACK");
                         System.out.println("CHOOSE:");
                         
                         String subChoice = input.nextLine().trim().toLowerCase();
                         switch (subChoice) {
                             case "a":
                              for (int i =0;i<storedCount; i++) {
                               System.out.println("Message:" + storedMessages[i]);
                              }
                         break;
                             case "b":
                               displayLongestMessage();
                        break;
                             case "c":
                                 System.out.println("Enter message ID:");
                                 String searchID = input.nextLine().trim();
                                 boolean foundID = false;
                                 for ( int i=0;i<idCount; i++) {
                                   if (messageIDArray[i].equals(searchID)){
                                     System.out.println("Message:" + sentMessage[i]);
                                     foundID = true;
                                   }
                                 }
                     if(!foundID)System.out.println("ID NOT FOUND");
                     break;
                             case "d":
                                 System.out.println("Enter recipient:");
                                 String searchRecipient = input.nextLine().trim();
                                 boolean foundRecipient =false;
                                 for (int i = 0;i<sentCount;i++) {
                                   if (recipientArray[i].equals(searchRecipient)) {
                                       System.out.println("sentMessage[i]");
                                       foundRecipient = true;
                                   }
                                 }
                                 if (!foundRecipient)System.out.println("NO message fo:" + searchRecipient);
                                 break;
                             case "e":
                                 System.out.println("Enter message Hash:");
                                 String hash = input.nextLine().trim();
                                 boolean foundHash = false;
                                 for (int i=0;i<hashCount; i++) {
                                  if (messageHashArray[i].equals(hash)) {
                                    System.out.println("Deleted:" + sentMessage[i]);
                                    
                                    for(int j=i;j<hashCount-1;j++) {
                                     sentMessage[j] = sentMessage[j+1];
                                     messageHashArray[j] = messageHashArray[j+1];
                                    }
                                sentCount--;
                                hashCount--;
                                foundHash=true;
                                break;
                                  }
                                 }
                             if (!foundHash)System.out.println("Hash not found");
                             break;
                             case "f":
                                 displayReport();
                             case "g":
                                 readStoredMessagesFromJson();
                                 break;
                             case "0":
                                 backToMenu = true;
                                 break;
                             default:
                                 System.out.println("INVALID OPTION");
                         }
                       }
                       break;
                        
                    case "5":
                        displayLongestMessage();
                    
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


