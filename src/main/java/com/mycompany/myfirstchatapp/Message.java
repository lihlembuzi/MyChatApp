package com.mycompany.myfirstchatapp;

import java.util.Random;//importing random to generate a random message id
import java.util.Scanner;//importing scanner to allow user input
import org.json.JSONObject;//importing json object to allow use of json
import org.json.JSONArray;//importing json array to multiple details

class Message {//beginning of class Message
   JSONArray storedMessages = new JSONArray();//object for json
  
         public String createMessageId() {//opening
        //creating an object for the random class
        Random random = new Random();// object for random

        StringBuilder build = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            //declaring variable
            int digit = random.nextInt(10);
            build.append(digit);
        }
        return build.toString();
    }//closing
    public String createMsgHash(String messageId, String messageNumber, String message){//start of method
    String[] words = message.trim().split(" ");
    return messageId.substring(0,2) + ":" + messageNumber + ":" +  words[0].toUpperCase() + words[words.length -1 ].toUpperCase();
    }//end of method
    

    
   String checkRecipientCell(String recipientNumber){//method to ensure that recipient cell begins with +27 and contaains 9 digits

       if(recipientNumber.length()== 12 && recipientNumber.startsWith("+27")){
           System.out.println("<<<Recipient cell successfully captured>>>");
           return "Valid";
       }else{
           System.out.println("<<<Ensure that your number begins with +27 and is 10 characters in length>>>");
           return "Invalid";
            }
      
   }
   //method to ask the user if they want to store,send or delete their message
   String SentMessage(String message,String messageID,String messageHash,String recipientCell){//method to ask the user If the would like to send,store or disregard the message 
       Scanner userInput = new Scanner(System.in);
       int options = 0;
       
           System.out.println("Would you like to: "
                   + "\n1)Send "
                   + "\n2)Store"
                   + "\n3)Disregard the message");
           options = userInput.nextInt();
           
           switch(options){
               case 1:
                   if(message.length()>250){// if the message is > than 250 characters then it will display the message below
                       System.out.println("<<<Please enter a message of less than 250 charcaters>>>");
                   }else{
                       System.out.println("<<<Message sent>>>");
                   return "Sent";
                   
                   }
                   break;
               case 2:
                   //we call the JSONObject in the message class because we want to be able to store the messages send if the user chooses to store
                   storeMessages(messageID,recipientCell,message,messageHash);
                   System.out.println("<<<Message stored>>>");
                   
                   return "Stored";
                   
               case 3:
                   
                   System.out.println("<<<Message has been disregarded>>>");
                   return "Deleted";
                   
               default:
                   System.out.println("<<<Invalid option>>>");  
           }
   
        return "";
   }
   //method to print out the details on of the message
  String printMessage(String messageID, String recipientCell, String message){//method to print out the messages
        return "MessageID: " + messageID +
               "\nRecipient: " + recipientCell +
                "\nMessage: " + message;
               
  
}//method to calculate the total number of messages sent
  int numOfMessages = 0;// initialising number of messages
  int returnTotalMessage(){// calling the method to return total number of messages
  numOfMessages++;
  return numOfMessages;
   
  }//message to store the message details in json
  public void storeMessages(String messageID, String recipientCell, String message, String messageHash ){
      
      JSONObject json = new JSONObject();
      
      json.put("MessageID", messageID);
      json.put("Message Hash", messageHash);
      json.put("Recipient cell", recipientCell);
      json.put("Message", message);
     
      storedMessages.put(json);
  }//method to print out the details
   public JSONArray getStoredMessages(){
       return storedMessages;
   } 
  }//end of Message class
  

//dont forget to comment bro
  








