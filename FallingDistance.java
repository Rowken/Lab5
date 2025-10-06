import java.util.Scanner;

/**
 * Program Description
 * 1) Fill in steps
 * 
 * @author Rowan Cutler
 * @version v1.0
 * @since 10/4/2025
 */

public class FallingDistance{ 
    //public constant for acceleration
    public static final double ACCELERATION = 9.8;  
     
       
    public static void main (String[] args) {
         Scanner input = new Scanner(System.in);//create Scanner object
        final double g = 9.8;
        double distance; //double var for distance
        int numOfSecs; //int var for numOfSecs
        System.out.println("Please enter how many seconds to compute:");//Display Please enter how many seconds to compute:
        numOfSecs = input.nextInt();//get input from user for numOfSecs
       
        //Display Time(secs) Distance(m) such that the output lines up nicely.  Think escape chars here (ie \t
        //Possibly add ========= under Time and Distance, see Lab5 output example
        System.out.println("Time(secs) Distance(m)");
        System.out.println("========= ===========");
        for (int t = 1; t <= numOfSecs; t++) {
           distance = getDistance(t,g);
         
         
           System.out.println(t + "\t" + String.format("%.1f",distance));
          
        }
        
        //for loop that runs for each second
        //  distance is assigned by getDistance() that passes current second from for loop
        //  Display current second and distance with nice formatting (2 dec places for distance).  printf will work well here
    } //end main
    /**
     * Put getDistance javadocs here.  Include description along with @param and @return tags
     */
     public static double getDistance(int t,double g) {
        return 0.5*g*t*t ;
    
    }//Create getDistance header with correct return type and parameter.  Since static method is calling, must be static. Can be public or private
        //the body just needs to be a single statement, a return that calculates distance.  See Lab5 for the form
}//end class