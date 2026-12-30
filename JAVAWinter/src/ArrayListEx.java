//2026.01.08
import java.util.*;
public class ArrayListEx {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            System.out.print("이름을 입력하세요>> ");
            names.add(sc.next());
        }
        for (String name : names) {
            System.out.print(name+" ");
        }
        String longest = names.get(0);
        for (String name : names) {
            if (name.length() > longest.length()) {
                longest = name;
            }
        }
        System.out.print("\n가장 긴 이름은: " + longest);
        sc.close();
    }
}
