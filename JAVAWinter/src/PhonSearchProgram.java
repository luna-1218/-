//2026.01.12
import java.util.*;
import java.io.*;
public class PhonSearchProgram {
    public static void main(String[] args) {
        HashMap<String,String> phoneMap=new HashMap<>();
        String filePath ="c:\\temp\\Phone.txt";
        try (BufferedReader br =new BufferedReader(new FileReader(filePath))){
            String line;
            while ((line = br.readLine())!=null){
                String []data=line.split(",");
                if(data.length==2){
                    String name=data[0].trim();
                    String phone=data[1].trim();
                    phoneMap.put(name,phone);
                }
            }
        }catch (IOException e){
            System.out.println("파일 읽기 오류 발생");
            return;
        }
        Scanner scanner=new Scanner(System.in);
        System.out.println("검색할 이름을 입력하세요 : ");
        String searchName = scanner.nextLine();
        if(phoneMap.containsKey(searchName)){
            System.out.println(searchName+"의 전화번호 : "+phoneMap.get(searchName));
        }else {
            System.out.println("해당 이름이 없습니다.");
        }
        scanner.close();
    }
}
