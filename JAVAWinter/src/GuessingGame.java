//2026.01.07
import java.util.Random;
import java.util.Scanner;
public class GuessingGame {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int answer = random.nextInt(100) + 1;
        int input;

        System.out.println("======숫자 맞춫기 게임=====");

        System.out.print("1과 100 사이의 정수를 입력하세요 : ");
        input = scanner.nextInt();

        while (true) {
            if (input < answer) {
                System.out.print("더 큰 수로 입력하세요 : ");
                input = scanner.nextInt();
            } else if (input > answer) {
                System.out.print("더 작은 수로 입력하세요 : ");
                input = scanner.nextInt();
                    } else {
                        System.out.print("축하합니다! 정답입니다.");
                        break;
                    }
                }
                scanner.close();
    }
}
