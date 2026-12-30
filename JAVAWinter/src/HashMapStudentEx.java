//2026.01.08
import java.util.HashMap;
import java.util.Scanner;

class Student{
    int id;
    String tel;
    public Student(int id,String tel){
        this.id=id;
        this.tel=tel;
    }
}
public class HashMapStudentEx {
    public static void main(String[] args) {
        HashMap<String ,Student>map=new HashMap<String,Student>();
        map.put("홍길동",new Student(1,"010-1111-1111"));
        map.put("홍동길",new Student(2,"010-2222-2222"));
        map.put("길동홍",new Student(3,"010-3333-3333"));

        Scanner scanner=new Scanner(System.in);
        while (true){
            System.out.println("검색할 이름?");
            String name=scanner.nextLine();
            if(name.equals("종료")){
                System.out.println("종료합니다.");
                break;
            }
            Student student=map.get(name);
            if(student==null){
                System.out.println(name+"은 없는 사람입니다.");
            }else System.out.println("id: "+student.id+",전화: "+student.tel);
        }scanner.close();
    }
}
