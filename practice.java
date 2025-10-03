class InvalidageException extends java.lang.Exception
{
   InvalidageException(String s)
{
   super(s);
}
}
class agevalidate
{
    void checkage(int age)
    {
        try {
            if(age<1||age>150)
            {
                throw new InvalidageException("under age");
            }
            else
            {
                System.out.println("valid age");
            }
        } catch (java.lang.Exception e) {
            System.out.println("eligible age"+e);
        }
    }
}
public class practice 
{
    public static void main(String[] args)
     {
       agevalidate obj=new agevalidate();
       obj.checkage(2);
    }    
}
