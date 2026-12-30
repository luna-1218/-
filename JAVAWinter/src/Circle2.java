//2026.01.07
public class Circle2 {
    int radius;
    String name;

    public Circle2(){
        radius =1;
        name="";
    }
    public Circle2(int r,String n){
        radius =r;
        name=n;
    }
    public double getArea(){
        return 3.14*radius*radius;
    }
    public static void main(String[] args) {
        Circle2 pizza =new Circle2(10, "자바피자");
        double area=pizza.getArea();
        System.out.println(pizza.name+"의 면적은 "+area);

        Circle2 donuts = new Circle2();
        donuts.name ="도넛피자";
        area= donuts.getArea();
        System.out.println(donuts.name+"의 면적은 "+area);
    }
}
