import java.io.BufferedReader;
import java.io.FileReader;
public class Filereader 
{
    public static void main(String[] args) {
        try {
            
            FileReader fr=new FileReader("filereader1.txt");
            BufferedReader br=new BufferedReader(fr);
            String line=br.readLine();
            while (line!=null) {
                System.out.println(line);
                line=br.readLine();
                
            }
        } 
        catch (java.lang.Exception e) 
        {
           System.out.println("fails");
        }
        
    }    
}
