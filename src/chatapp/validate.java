/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chatapp;

/**
 *
 * @author vukey
 */
public class validate {
    private String savedPassword="" ;
    private String savedUsername="" ;
    private String SavedLastName="" ;
    
    public void SaveInfo(String username , String password,String name){
        this.savedUsername = username;
        this.savedPassword=password;
        this.SavedLastName=name;
    }
    
    
     public  boolean userName(String name) {
         if (name.contains("$") && name.length() == 8) {
             return true;
         }else{
             return false;
         }
     }
    
    public  boolean password(String password) {
        if (password.matches("^(?=.[0-9])(?=.[a-z])(?=.[A-Z])(?=.[!@#$%^&*])(?=\\S+$).{5,}$")) {
            return true;
        }else {
            return false;
        }
    }
//    public  boolean email(String email) {
//        if (email.matches("^(?=.[0-9])(?=.[a-z])(?=.[A-Z])(?=.[!@#$%^&*])(?=\\S+$).{5,}$")) {
//             return true;
//        }else {
//            return false;
//        }
//    }
    
    public  boolean cellPhone(String cellphone){
        if (cellphone.matches("^(\\+27|0)[6-8][0-9]{8}$")){
            return true;
        }else {
            return false;
        }
    }
    
    public  boolean loginUser(String username, String password) {
        
        return username.equals(savedUsername) && password.equals(savedPassword);
        
    }
        

    public  String returnLoginStatus(boolean loginSucess) {
        
        
    
        if (loginSucess) {
            return "Welcome" + savedUsername + "" + SavedLastName + "it is good to see you again";
        }else{
            
            return "Failed to login";
        }
        
    }
    
    
}