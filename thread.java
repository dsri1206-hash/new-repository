class A extends Thread
{
    public void run()
    {
        for(int i=0;i<10;i++)
        {
            System.out.println("hi");
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                
                e.printStackTrace();
            }
        }
    }
}
class B extends Thread
{
    public void run()
    {
         for(int i=0;i<10;i++)
        {
            System.out.println("bye");
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
               
                e.printStackTrace();
            }
        }
    }
}
public class thread
 {
    public static void main(String[] args) 
    {
        A a1=new A();
        B b1=new B();
        a1.setPriority(5);
        b1.setPriority(3);
        a1.start();
        b1.start();
        
        
    }
 }