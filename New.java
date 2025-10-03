import java.util.Scanner;
class NotvalidException extends java.lang.Exception
{
    NotvalidException(String s)
    {
        super(s);
    }
}
public class New {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
      try {
        int age=obj.nextInt();
        if (age<18)
        {
            throw new NotvalidException("under age");
        }
      } catch (java.lang.Exception e) 
      {
       System.out.println(e);
      }
       
        
    }
}
    

