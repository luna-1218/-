//2026.01.05
import java.util.Scanner;
public class ExchangeRate1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("선택하세요(원화>>달러:1,달러>>원화:2) : ");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.print("바꿀 금액 : ");
            double won = sc.nextDouble();

            System.out.print("지금 환율 : ");
            double rate = sc.nextDouble();

            double dollar = won / rate;
            System.out.printf("달러로 변환하면 : %.2f달러", dollar);

        } else if (choice == 2) {
            System.out.print("바꿀 달러 : ");
            double dollar = sc.nextDouble();

            System.out.print("지금 환율 : ");
            double rate = sc.nextDouble();

            double won = dollar * rate;
            System.out.printf("원화로 변환하면 : %.2f원", won);

        } else {
            System.out.println("잘못된 선택입니다.");
        }
        sc.close();
    }
}
