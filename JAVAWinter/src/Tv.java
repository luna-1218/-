//2026.01.05
public class Tv {
    int channel;
    int volume;
    int power; // 0: OFF, 1: ON

    void powerToggle() {
        if (power == 0) {
            power = 1;
            System.out.println("TV가 켜졌습니다.");
        } else {
            power = 0;
            System.out.println("TV가 꺼졌습니다.");
        }
    }

    void channelUp() {
        if (power == 1) {
            channel++;
            System.out.println("채널: " + channel);
        } else {
            System.out.println("TV가 꺼져 있습니다.");
        }
    }

    void volumeUp() {
        if (power == 1) {
            volume++;
            System.out.println("볼륨: " + volume);
        } else {
            System.out.println("TV가 꺼져 있습니다.");
        }
    }
}
