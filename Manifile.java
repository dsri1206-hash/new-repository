import java.io.BufferedWriter;
import java.io.FileWriter;
public class Manifile {
    public static void main(String[] args) {
        try
        {
        FileWriter fw=new FileWriter("file.txt",true);
        BufferedWriter bw=new BufferedWriter(fw);
            bw.write("Hello");
            bw.newLine();
            bw.append("sathish");
            bw.close();
            
        }
        catch(java.lang.Exception e)
        {
            System.out.println(e);
        }
    }
    
}
