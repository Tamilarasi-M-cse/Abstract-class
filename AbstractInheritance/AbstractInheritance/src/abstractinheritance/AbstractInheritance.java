package abstractinheritance;

import java.util.*;
import java.util.Scanner;
abstract class ATM {
    abstract void Process ();
    void PlacingCard(){
        System.out.println("Placing the card in the ATM");
    }
}
class MainProcess extends ATM{
    void Process(){
        System.out.println("Withdrawal money from the ATM");
   
    }
    void checking(){
        System.out.println("Checking the balance");
    }

       void depositing(){
        System.out.println("depositing the money");
       }
}
    
public class AbstractInheritance {  
    public static void main(String[] args) {
        
          MainProcess account = new MainProcess();
          account.PlacingCard();
          account.Process(); 
          account.checking();
          account.depositing();


    }  
}