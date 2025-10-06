import java.util.Scanner;
import java.io.*;  //Note - Since we are using multiple classes from java.io, we can use the * wildcard vs listing each individually.  Any 2+, it is best to use *

/**
 * Program Description
 * 1) Fill in steps
 * 
 * @author Rowan Cutler
 * @version v1.0
 * @since `10/5/25
 */
public class Grades{ 
    public static void main (String[] args) throws IOException{  //look how small main() is when we divide and conquer into (resusable) methods!  Only 4 lines!!!
        String inFile, outFile;//String vars inFile, outFile for the file names
        inFile = getInFile();//set inFile using getInFile()
        outFile = getOutFile();//set outFile using getOutFile()
        processFile(inFile,outFile);//call processFile() with inFile and outFile as arguments
        
    }//end main

    /**
     * Uses Scanner to get and return input file name
     * @return name of file from Scanner  //NOTE - Description only for return
     */
    public static String getInFile(){
        String inputtedFile; //create String var
        Scanner input = new Scanner(System.in); 
        System.out.println("Enter the name of the input file\nPlease use .txt file format example(Grades.txt)");//Create Scanner object tied to System.in (ie keyboard) and message to user like-Enter the name of the input file (ie input.txt).  
        inputtedFile = input.nextLine();//Assign to String var from above via keyboard.nextLine()
        File myFile; //create File var
        myFile = new File(inputtedFile);//create a new File object with String var from above as argument and assign to File var from above
        while (myFile.exists() != true) {
            System.out.println("Could not find that file.. Did you use .txt file format?\nTry again :)");
            inputtedFile = input.nextLine();
            
        }//create a while loop pit to ensure that file .exists (remember if it exists, you don't need to be in the pit.  Think ! here
        return inputtedFile;

        }
    
       public static String getOutFile() {
        String outputtedFile;
        Scanner input = new Scanner(System.in);
        System.out.println("Please provide the name of the file to use for ");
        outputtedFile = input.nextLine();
        return outputtedFile;
            
        }
    
       public static String processFile(String inFile, String outFile) throws IOException{
         File myinFile = new File(inFile);
         File myoutFile = new File(outFile);
         Scanner filereader = new Scanner(myinFile);
         System.out.println("Your grades where processed and was sent to:\n"+myoutFile);
          int a,b,c,d,f; a=0;b=0;c=0;d=0;f=0;
         PrintWriter output = new PrintWriter(myoutFile);
          while (filereader.hasNextInt()) {
          int score; 
         
           score =  filereader.nextInt();
          
          if (score >= 90) {
              a++;
            
            
            
            } else if (score >= 80) {
             b++;
            
            } else if (score >= 70) {
             c++; //fun fact this is hello world in C++ std::cout<< "Hello World!";
                   //as someone who had done C++ in the past, java feels its big brother!  
                
             
            } else if (score >= 60) {
              d++;
                
            } else {
              f++;
                
            }
           
           
             
            
        }
           
           output.println("The amount of letter grades you have is as follows\n"+a+" A's\n"+b+" B's\n"+c+" C's\n"+d+" D's\n"+f+" F's" );
            output.close();
        return "";
        
        
        
        
        
        
        }
    
    
    
    
    
    
    }
   
//end Grades class
