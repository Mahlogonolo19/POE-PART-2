/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chatapp;

/**
 *
 * @author User
 */
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class Message {
    
  private String recipient;
  private String messageText;
  private String messageID;
  private String messageHash;
  private int messageNumber;
  
  private static ArrayList<String> sentMessages = new ArrayList<>();
  private static int totalMessageSent = 0;
  
  //constructor
  public Message(String recipient, String messageText, int messageNumber) {
   
   this.recipient = recipient;
   this.messageText = messageText;
   this.messageNumber = messageNumber;
   
   messageID = generateMessageID();
   messageHash = creatMessageHash();    
  }
  //CHECKING IF MESSAGE ID WORKS
public boolean checkMessageID() {
   
    if (messageID.length() <=10) {
      return true;
    } else {
        return false;
    }
}  
//checking if cellphones number works
public String checkRecipientCell() { 
 if (recipient.length() == 12 && recipient.startsWith("+27")) 
 
 { return"Cell phone number successfully captured,"; 
 } else { return"Cell phone number is incorrectly formatted or does not contains" 
         + "(+27)S.A international code.please try again";
 } 
}   
//CREATING MESSAGE HASH
public String creatMessageHash() {
    String[] words = messageText.split(" ");
    String firstWord = words[0];
    String lastWord = words[words.length-1];
    String hash = messageID.substring(0,2) + ":" + messageNumber + ":" + firstWord + lastWord;
    
    
    hash = hash.toUpperCase();
    
    return hash; 
}

public String sentMessage(Scanner scanner) {
  System.out.println("\n What would you like to do?");
  System.out.println("1.Send message");
  System.out.println("2.Discard message");
  System.out.println("3.Store message to send later");
  System.out.println("Enter your option:");
  String option = scanner.nextLine().trim();
     return userOption(scanner, option);
}
  
  public String userOption(Scanner scanner, String option) {
      System.out.println("Enter your option:");
      
      switch (option) {
          case "1":
            totalMessageSent++;
            sentMessages.add(printMessage());
            
            return "Message sent successfully";
            
          case "2":
             return "Press 0 to delete the message";
             
          case "3":
              storedMessage();
              return "Message stored successfully";
          default:
              return "Invalid";
      }
  }
        public String printMessage() {
            return
                 "Message ID: " + messageID + "\n" +
                 "Message Hash: " + messageHash + "\n" +
                 "Recipient: " + recipient + "\n" +
                 "Message: " + messageText;
        }
        public static int returnTotalMessages() {
            return totalMessageSent;
        }
        
        //Method to store message in JSON Format
        public void storedMessage() {
            String json = "{\n";

            json += "\"messageID\": \"" + messageID +"\",\n";
            json += "\"messageHash\": \"" + messageHash + "\",\n";
            json += "\"recipient\": \"" + recipient + "\",\n";
            json += "\"message: " + messageText + "\",\n";

            json += "}";   
            
                try {

            FileWriter saveFile = new FileWriter("messages.json", true);

            saveFile.write(json);

            saveFile.close();

            System.out.println("Message saved.");

              }
            catch (IOException problem) {

           System.out.println("Could not save message.");

              }
          }
            private String generateMessageID() {
                Random random = new Random();
                StringBuilder id = new StringBuilder();
                for (int i = 0;i <10; i++) {
                    id.append(random.nextInt(10));
                }
                return id.toString();
            }
            
            public String getMessageID()   { return messageID; }
    public String getMessageHash() { return messageHash; }
    public String getRecipient()   { return recipient; }
    public String getMessageText() { return messageText; }

    public static ArrayList<String> getSentMessages() { return sentMessages;
}
} 