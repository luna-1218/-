//2026.01.08
import java.util.*;
public class HMDEx {
    public static void main(String[] args) {
        HashMap<String,String>dic=new HashMap<String,String>();

        dic.put("안녕하세요","Merhaba");
        dic.put("감사합니다","Teşekkürler");
        dic.put("미안합니다","Üzgünüm");
        dic.put("사랑해","Seni seviyorum");
        dic.put("만나서 반가워","Tanıştığıma memnun oldum");

        Scanner scanner=new Scanner(System.in);
        while(true){
            System.out.println("튀르키예어 중 찾고 싶은 단어는?");
            String Turkey =scanner.next();
            if(dic.equals("종료")){
                System.out.println("종료합니다...");
                break;
            }
            String kor = dic.get(Turkey);
            if(kor==null)
                System.out.println(Turkey +"는 없는 단어 입니다.");
            else
                System.out.println(kor);
        }
        scanner.close();
    }
}
