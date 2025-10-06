import java.util.Scanner;

/**
 * Program Description
 * 1) setss up variables
 * 2) asks for a number greater then two
 * 3) sends input to another method
 * 4) other methode determines if number is prime
 * 5) returns a boolean value
 * 6) boolean value is compared (true = "its prime!", false = "anything but prime!")
 * 7) do while loop condition runs as long as the user inputs 'yes' to trying a different number.
 * 
 * 
 * @author Rowan Cutler
 * @version v1.0
 * @since 01/9/00
 */
public class Prime{ 
    public static void main (String[] args) {
        boolean isPrime;//boolean var isPrime
        int number;  //int var number            //original number to test
        String playagain; //String var playAgain      //string to test to calc another number
        do {
         //optimus PRIME! vs megatron   ;)
        
             Scanner input = new Scanner(System.in); 
             System.out.println("Enter a whole number greater then 2..\nThen i'll test if its prime");
            number =  input.nextInt();
            isPrime = testForPrime(number);
            
            if (isPrime){
              System.out.println(number + " is a prime number!\nType in yes to try another number, no to quit"); 
                playagain = input.next();
            } else {
                   System.out.println(number + " is not a prime number. \nType in yes to try another number, no to quit"); 
                 playagain = input.next();
            }
                
         
             
        } while (playagain.equals("yes"));
    }
       public static boolean testForPrime(int number) {
         if (number % 2 != 0 ) {
             
             return true;
            
            } else {
         return false;
        }
        /**
        * javadocs:                                                   
        * description >> this method determnes if the number provided is prime using modulas (remainder) 
        *              > within two methods, all working as a band intertwined code.    
        * 
        * @param methode takes in <int>"number" var for calculation
        *
        * @return method returns boolean var for  conditional comparision in main
        * 
        * 
        */
          
          
     
            
           
    
        }
} 
        

   