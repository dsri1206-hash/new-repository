interface A
{
    void dis();//one abstract method must
}
public class Lambda
 {
    public static void main(String[] args) {
        //functional interface
        // A obj=new A() 
        // {
        //     public void dis()
        //     {
        //         System.out.println("Hi");
        //     }
            
        // };
        A obj=()->{System.out.println("hi");};//Lambda expression
            
        obj.dis();
        
    }
}
