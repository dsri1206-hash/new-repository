class Teacher
{
    int mark;
    static String name;
}
public class Static{
    public static void main(String a[])
    {
        Teacher t1=new Teacher();
        t1.mark=56;
        Teacher.name="sridhar";
        Teacher t2=new Teacher();
        // if wand to call the static variable we not need to create a class object of the class.
        //we can directly call the static variable like classname.variable name.
        Teacher.name="kishore";//in a static variable the last assigning value is overwrite the all assigning value before
         t2.mark=66;
        System.out.println(Teacher.name);
    }
}