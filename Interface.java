interface Animal 
{
int mark=20;//implicitly public static final// in interface there is no constructor
void sound();//Abstract method    
}
class cat implements Animal
{
    
    @Override
    public void sound() {
        System.out.println("cat");
    }
}

public class Interface
 {
    public static void main(String[] args) {
      cat c1=new cat();
      c1.sound();
     // c1.mark=2;
        
    }
}
