interface playable
{
    void playmusic();
}
class Guitar implements playable
{
    @Override
    public void playmusic() {
        System.out.println("play a Guitar");
    }

}
class piano extends Guitar

{
    @Override
    public void playmusic() {
        
        super.playmusic();
        System.out.println("play piano");
    }
}
public class Demo {
    public static void main(String[] args) {
        piano p1=new piano();
        p1.playmusic();
        
    }
}
