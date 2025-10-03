public class Demo1
 {
    public static void main(String[] args)
     {
        int age=0;
        try
        {
             age =1;
            if (age<=1)
            {
                throw new ArithmeticException("age should be greater than 1");// explicitly throw a error
            }
        }
        catch(ArithmeticException a)
        {
            System.out.println(a);
        }
        System.out.println(age);
    }
}
