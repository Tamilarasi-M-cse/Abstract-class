
import java.util.*;
import java.util.Scanner;

abstract class Bike {  
    abstract void price(); 
    void start() {   
        System.out.println("bike started");  
    }  
}  
class Honda extends Bike {  
    void price() {    
        System.out.println("costly");  
    }  
    void available(){
         System.out.println("Sold Out"); 
    }
}  
public class AbstractInheritance1{  
    public static void main(String[] args) {  
        Honda d1 = new Honda();  
        d1.start(); 
        d1.price(); 
        d1.available(); 
    }
}


