class Person
{
    public String name;
    protected int age;
   // private int securitynum;
    String address;
Person(String name,int age,int securitynum,String address)
{
this.name=name;
this.age=age;
//this.securitynum=securitynum;
this.address=address;
}
}
class Employee extends Person
{
   
    Employee(String name,int age,int securitynum,String address)
    {
        super(name,age,securitynum,address);
    }

}
public class Excesice {
    public static void main(String[] args) {
        Employee e1=new Employee("sri",26,1,"rajiv");
      
        System.out.println(e1.name+e1.age+e1.address);
    }
}
