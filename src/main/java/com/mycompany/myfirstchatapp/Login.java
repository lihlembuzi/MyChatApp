package com.mycompany.myfirstchatapp;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Login {
  
private String username,password,phoneNumber;//declaration of variables
    
        public Login(String   username,String password,String phoneNumber){//constructer 
        this.username = username;
        this.password = password;
        this.phoneNumber = phoneNumber;
       
    }
    public boolean checkUsername(){//method to check the username
        return username.length()<=5 && username.contains("_");
    }
    public boolean checkPasswordComplexity(String password){//method to check the password complexity
/*assigning the following values to false because we have to assume that the user enters a password
that doesnt meet the requirement*/
        boolean hasADigit = false;
        boolean hasAnUpperCase = false;
        boolean hasSpecialCharacter = false;
        boolean minimumLength = false;      
        
        for(int i = 0; i<password.length(); i++){//creating a loop to count all chracters of the password
            char myChar = password.charAt(i);//char sequence to go through the characters one by one
            
        if(Character.isDigit(myChar)){
            hasADigit = true;
        }
        if(Character.isUpperCase(myChar)){
            hasAnUpperCase = true;
        }
        if(!Character.isLetterOrDigit(myChar)){
            hasSpecialCharacter = true;
        }
        if(password.length()>=8){
            minimumLength = true;
        }
         
    }
        return hasADigit && hasAnUpperCase && hasSpecialCharacter && minimumLength;
}
    public boolean checkCellPhoneNumber(){
        String phoneNumberChecker = "\\+27\\d{9}$";//enusures the number starts with +27 and has 9 digits
        Pattern regexPattern = Pattern.compile(phoneNumberChecker);
        Matcher match = regexPattern.matcher(phoneNumber);
        return match.matches();
    }
    public String registerUser(){//method to register the user
        if(!checkUsername() || !checkPasswordComplexity(password) || !checkCellPhoneNumber()){
    return ("Username,Password or Cellphone number is incorrectly formatter registration failed");
        }else{
      return "You have successfully been registered";
        }  
  }
    public boolean loginUser(String verifyUsername,String verifyPassword){//method to login the user
        return this.username.equals(verifyUsername) && this.password.equals( verifyPassword);
    }
    public String returnLoginStatus(String verifyUsername,String verifyPassword){//mrthod to return the status
        
         if(loginUser(verifyUsername,verifyPassword)){
             return "Login Successful!";
         
         }else{
         
    }
           return "Login Unsuccessful,Try Again";
 }
    
}//end of login class



  


