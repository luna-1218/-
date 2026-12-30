package wvh1403_05;

abstract class Switch {
    boolean power;
    int brightness;
    void up() {
        brightness += 1;
        System.out.println("밝기 : " + brightness + "(+1)");
    }
    void down() {
        brightness -= 1;
        System.out.println("밝기 : " + brightness + "(-1)");
    }
}
class SmartPhone extends Switch {
    int battery;
    SmartPhone() {
        brightness = 50;
    }
    void condition(int n) {
        battery = n;
        if (battery > 0) {
            power = true;
        }
        now();
    }
    void now() {
        System.out.println("==SmartPhone==");
        System.out.println("배터리 : " + battery);
        System.out.println("밝기 : " + brightness);
    }
}
class Monitor extends Switch {
    Monitor() {
        brightness = 100;
    }
    void condition(int n) {
        if (n > 0) {
            power = true;
        }
        now();
    }
    void now() {
        System.out.println("==Monitor==");
        System.out.println("전원 : " + (power ? "ON" : "OFF"));
        System.out.println("밝기 : " + brightness);
    }
}
public class Main {
    public static void main(String[] args) {
        SmartPhone phone = new SmartPhone();
        Monitor monitor = new Monitor();

        phone.condition(30);
        phone.up();
        monitor.condition(1);
        monitor.down();
        monitor.condition(1);
        monitor.down();
    }
}
