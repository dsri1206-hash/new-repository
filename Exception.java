import java.util.InputMismatchException;
import java.util.Scanner;

public class Exception {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int a=0;
       try
       {
        a=obj.nextInt();
        System.out.println(a);
        System.out.println(obj);// to close a warning of a and obj
       }
       catch(InputMismatchException e)
       {
System.out.println(e);
       }
       finally    
       {
        System.out.println("finished"); //used for  resources open and close .it is compulsory run syntax
       }
        // catch(ArithmeticException e)
        // {
        //     System.out.println("ArithmeticException"+e);
        // }
        System.out.println("program end");
        
       
    }
    
}
