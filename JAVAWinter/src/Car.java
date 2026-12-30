//2026.01.05
public class Car {
    int power; // 0: OFF, 1: ON
    int go;    // 0: 정지, 1: 주행
    int stop;  // 0: 안멈춤, 1: 멈춤
    int light; // 0: OFF, 1: ON

    void powerToggle() {
        if (power == 0) {
            power = 1;
            System.out.println("시동이 켜졌습니다.");
        } else {
            power = 0;
            go = 0;
            stop = 1;
            System.out.println("시동이 꺼졌습니다.");
        }
    }

    void go() {
        if (power == 1) {
            go = 1;
            stop = 0;
            System.out.println("차가 출발합니다.");
        } else {
            System.out.println("시동이 꺼져 있습니다.");
        }
    }

    void stop() {
        if (power == 1) {
            go = 0;
            stop = 1;
            System.out.println("차가 멈췄습니다.");
        } else {
            System.out.println("시동이 꺼져 있습니다.");
        }
    }
    void lightToggle() {
        if (light == 0) {
            light = 1;
            System.out.println("라이트 ON");
        } else {
            light = 0;
            System.out.println("라이트 OFF");
        }
    }
}

