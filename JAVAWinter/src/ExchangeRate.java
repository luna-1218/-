//2026.01.05
import java.util.Scanner;
public class ExchangeRate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("바꿀 금액: ");
        double won = sc.nextDouble();

        System.out.print("지금 환율: ");
        double rate = sc.nextDouble();

        double dollar = won / rate;

        System.out.printf("달러로 변환하면: %.2f", dollar);
        sc.close();
    }
}
