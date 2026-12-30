//2026.01.06
abstract class Player{
    abstract void play(int pos);
    abstract void stop();
}
class AudioPlayer extends Player{
    void play(int pos){
        System.out.println(pos+"위치부터 play합니다.");
    }
    void stop(){
        System.out.println("재생을 멈춥니다.");
    }
}
class CDPlayer extends Player{
    void play(int pos) {
        System.out.println(pos+"트랙에서 play합니다.");
    }
    void stop() {}
}
public class PlayerTest {
    public static void main(String[] args) {
        Player ap=new AudioPlayer();
        ap.play(100);
        ap.stop();
        Player cp=new CDPlayer();
        cp.play(1000);
        cp.stop();
    }
}
