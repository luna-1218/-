//2026.01.05
import java.util.Scanner;
public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("첫번째 숫자를 입력하세요: ");
        double num1 = sc.nextDouble();

        System.out.print("기호를 입력하세요(+, -, *, / ): ");
        char op = sc.next().charAt(0);

        System.out.print("두 번째 숫자 입력: ");
        double num2 = sc.nextDouble();

        double result = 0;

        if (op == '+') {
            result = num1 + num2;
        } else if (op == '-') {
            result = num1 - num2;
        } else if (op == '*'){
            result = num1 * num2;
        } else if (op == '/') {
            result = num1 / num2;
        } else {
            System.out.println("잘못된 연산자입니다.");
            return;
        }
        System.out.println("계산 결과");
        System.out.print(result);
    }
}