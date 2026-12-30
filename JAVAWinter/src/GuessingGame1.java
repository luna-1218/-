// 2026.01.07
import java.util.Random;
import java.util.Scanner;

class NumberQA {
    Random random = new Random();
    Scanner scanner = new Scanner(System.in);

    int answer = random.nextInt(100) + 1; // 1~100
    int input;
    int count = 0;

    public void startGame() {
        System.out.println("======숫자 맞추기 게임=====");
        System.out.println("1과 100 사이의 숫자를 맞춰 보세요. ");
        System.out.println("=======================");

        while (true) {
            count++;
            System.out.print("숫자를 입력하세요 : ");
            input = scanner.nextInt();

            if (input < answer) {

                System.out.println("더 큰 수를 시도해보세요");

            } else if (input > answer) {
                System.out.println("더 작은 수를 시도해보세요: ");
            } else {
                System.out.println("축하합니다! 정답입니다: " + answer);
                System.out.print("시도 횟수: " + count);
                break;
            }
        }
    }
}

public class GuessingGame1 {
    public static void main(String[] args) {
        NumberQA numQA = new NumberQA();
        numQA.startGame();
    }
}
