//2026.01.05
import java.util.Scanner;
public class Calculator1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("========== 계 산 기 ==========");
            System.out.print("1. 정수를 입력하세요 >> ");
            int num1 = sc.nextInt();

            System.out.print("2. 연산자를 입력하세요(+, -, *, /) >> ");
            char op = sc.next().charAt(0);

            System.out.print("3. 정수를 입력하세요 >> ");
            int num2 = sc.nextInt();

            int result = 0;
            boolean valid = true;

            switch (op) {
                case '+':
                    result = num1 + num2;
                    break;
                case '-':
                    result = num1 - num2;
                    break;
                case '*':
                    result = num1 * num2;
                    break;
                case '/':
                    while (num2 == 0) {
                        System.out.print("0으로 나눌 수 없습니다. 다시 입력하세요 >> ");
                        num2 = sc.nextInt();
                    }
                    result = num1 / num2;
                    break;

                default:
                    System.out.println("잘못된 연산자입니다.");
                    valid = false;
            }

            if (valid) {
                System.out.println("***** 결과 : " + result + " *****");
            }

            System.out.print("\n계속 하시려면 Enter를 클릭하고, 끝내려면 'Q'를 입력하세요 >> ");
            sc.nextLine();
            String choice = sc.nextLine();

            if (choice.equalsIgnoreCase("Q")) {
                System.out.println("========== 계 산 기 종 료 ==========");
                break;
            }
        }

        sc.close();
    }
}
