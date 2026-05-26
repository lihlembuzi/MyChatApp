package com.mycompany.myfirstchatapp;

import java.util.Scanner;

public class MyFirstChatApp {

    public static void main(String[] args) {
    Message messageObj = new Message();//object for message class
       Scanner userInput = new Scanner(System.in);//Scanner object
         
       int options;
       String[]messages;
    
       
        //Asking for the full name of the user
                                                                                                                       
        System.out.println("===USER FULL NAME===");
        System.out.print("Enter your first name: ");
        String firstName = userInput.nextLine();
        System.out.print("Enter your last name: ");
        String lastName = userInput.nextLine();
        
        System.out.println("---------------------------------------------------------------------------------");
       
        
        
           boolean isValid = false;//loop contrrol variable
           
            while(!isValid){//To repeat if information is invalid
                 
             System.out.println("---------------------------------------------------------------------------------");
       
         //Asking user to enter details to proceed with registration
        System.out.println("===REGISTRATION===");
         
        System.out.println("Enter your username: ");
        String username = userInput.nextLine();
        
        System.out.println("Enter your password: ");
        String password = userInput.nextLine();
        
        System.out.println("Enter your phone number: ");
        String phoneNumber = userInput.nextLine();
    
       Login login = new Login(username,password,phoneNumber);//object for login class 
        
                
                boolean checkUsername = login.checkUsername();//method to checkUsername
                boolean checkPassword = login.checkPasswordComplexity(password);
                boolean checkPhonenumber = login.checkCellPhoneNumber();
                
           if(checkUsername){//calling method to check if the user name is valid
            System.out.println(" ");
           System.out.println("<<Username successfully captured>>");
       }else{ 
           System.out.println("""
                              Username is not correctly formatted;ensure that your username conatins
                              an underscore and is no more than five charcaters in length""");
           
       }
           System.out.println(" ");
           if(checkPassword){//calling method to check if the password is valid
           System.out.println("<<Password successfully captured>>"); 
       }else{
           System.out.println("""
                              Password is not correctly formatted;please ensure that the password contains
                              at least eight characters,a capital letter,a number and a special character""");
          
       }
         System.out.println(" ");
       if(checkPhonenumber){//calling method to check if the cellphone number is valid
           System.out.println("<<Phone number successfully captured>>");
       }else{
           System.out.println("""
                              Cell phone number is incorrectly formatted or does not contain an
                              international code""");
        
                   }
       
         ////////////////////////////////////////////
                        
            
          System.out.println(" "); 
          System.out.println("-------------------------------------------------------------------------------");
           System.out.println(login.registerUser());//calling method to print feedback from the registration
          
                 
       /////////////////////////////////////////////// 
        
        if(checkUsername && checkPassword && checkPhonenumber){

            isValid = true;  
         
            ////////////////////////////////////////////
                        
       
       //CALLING METHOD TO LOG IN THE USER
       
       System.out.println("-------------------------------------------------------------------------------");
            System.out.println("===LOGIN===");
          
            //Asking the user to verify their details by re-entering them
            System.out.println("Verify your username: ");
            String verifyUsername = userInput.nextLine();
            System.out.println("Enter your password: ");
            String verifyPassword = userInput.nextLine();
            
        if(login.loginUser(verifyUsername,verifyPassword)){//calling method to verify the users details
            System.out.println(" ");
            System.out.println("WELCOME " + firstName + " " + lastName + " ,it is great to see you again!.");
        }else{
            System.out.println("\nUsername or Password incorrect,please try again");
            System.out.println("\nLogin unsuccessful!");
        }
         System.out.println("--------------------------------------------------------------------------------");
        if(!login.loginUser(verifyUsername, verifyPassword)){//stops when the verification is unsuccessful and user is unable to login  
            break;
        }else{
          System.out.println(login.returnLoginStatus(verifyUsername, verifyPassword));  //Printing out the login in status
        System.out.println("--------------------------------------------------------------------------------");
              System.out.println("Welcome to QuickChat");//Start of part two
           }
        
   System.out.println("---------------------------------------------------------------------------------------");  
        
          
        
  
        do{//loop to ask a user to enter options
            
            System.out.println("\nChoose an option"
                    + "\nOption 1)Send Messages"
                    + "\nOption 2)Show recently sent messages"
                    + "\nOption 3)Quit");
            
            options = userInput.nextInt();
            userInput.nextLine();
         System.out.println("------------------------------------------------------------------------------------------------------------------ ");
        
              switch(options){
              case 1://user has chosen to send messages
                System.out.print("How many messages would you like to send?: ");
                int numberOfMessages = userInput.nextInt();//allows for user input 
                messages = new String[numberOfMessages];
               System.out.println("------------------------------------------------------------------------------------------------------------------ ");
    
                userInput.nextLine();
                 String recipientCell=""; //initialising recipient cell
                 String checkNumber;
                 
                do{//do while loop, so if the recipient cell is invalid it loops
               System.out.print("Enter a recipient Cellphone number: ");//asking for user input
              recipientCell = userInput.nextLine();//accepting userInput
                System.out.println("------------------------------------------------------------------------------------------------------------------ ");
    
                
        
               checkNumber = messageObj.checkRecipientCell(recipientCell);
                System.out.println("------------------------------------------------------------------------------------------------------------------ ");
                System.out.println(" ");
                
                }while(!checkNumber.equals("Valid"));
                
              
                for(int i = 0; i<messages.length; i++){
                    
                System.out.println("Enter message " + (i + 1) + " :" );//asking for userInput
                messages[i] = userInput.nextLine();//accepting userInput
                System.out.println(" ");  
                
            String messageID = messageObj.createMessageId();//calling the method to create a unique message ID
                
        System.out.println("------------------------------------------------------------------------------------------------------------------ ");
        System.out.println(" ");
        
        String messageHashCode = messageObj.createMsgHash(messageID, recipientCell, messages[i]);//creating the message hash
        System.out.println("<<<<<Message Details>>>>>".toUpperCase());
        System.out.println("Hash Code : " + messageHashCode);
      
    
         
     System.out.println(messageObj.printMessage(messageID, recipientCell, messages[i]));//calling the method to print message details
    
      String messageStatus = messageObj.SentMessage(messages[i],messageID,messageHashCode,recipientCell);//calling method for the user to chose whether they wanna store, send or delete
      System.out.println("------------------------------------------------------------------------------------------------------------------ ");   
      
    if(messageStatus.equals("Sent") || messageStatus.equals("Stored")){
    
  
        messageObj.returnTotalMessage();//calling method to print out the total numer of messages sent
    }
                
   
        
    System.out.println("------------------------------------------------------------------------------------------------------------------ ");
       
                } 
                System.out.println("You have sent: " + messageObj.numOfMessages + " message(s)");// prints out the number of messages after the user has entered all the messages
    System.out.println("------------------------------------------------------------------------------------------------------------------ ");
    
                break;
              case 2:
                  System.out.println(messageObj.getStoredMessages());//calling JSONObject method, to allow us to retrieve stored messages
                System.out.println("Show recently sent messages");
               
               break;    
               
              case 3:
                System.out.println("Quit");//to exit the program
               break;
               
              default:
                System.out.println("Invalid option");  
             
          
          }
      
        }     while(options != 3);
              break;
   
           
        }
}//end of while loop 
}//end of main method
}//end of main class

//dont forget to comment