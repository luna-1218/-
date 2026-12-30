package wvh1403_06;
import java.util.Scanner;

class Complex {
    private int real;   // 실수부
    private int imag;   // 허수부

    Complex(int r, int i) {
        real = r;
        imag = i;
    }
    Complex add(Complex c) {
        return new Complex(real + c.real, imag + c.imag);
    }
    String toStringForm() {
        if (imag >= 0)
            return real + " + " + imag + "i";
        else
            return real + " - " + (-imag) + "i";
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("첫 번째 복소수 입력 : ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.print("두 번째 복소수 입력 : ");
        int c = sc.nextInt();
        int d = sc.nextInt();

        Complex c1 = new Complex(a, b);
        Complex c2 = new Complex(c, d);
        Complex result = c1.add(c2);
        System.out.println(
                "결과 : (" + c1.toStringForm() + ") + (" + c2.toStringForm() + ") = " + result.toStringForm()
        );
    }
}
