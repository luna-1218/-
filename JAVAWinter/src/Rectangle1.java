//2026.01.07
public class Rectangle1 {
    int width;
    int height;
    public int getArea(){
        return width*height;
    }
    public Rectangle1(){
        this(1,1);
    }
    public Rectangle1(int w){
        width=w;
        height=10;
    }
    public Rectangle1(int w,int h){
        width=w;
        height=h;
    }
    public static void main(String[] args) {
        Rectangle1 rect1=new Rectangle1();
        System.out.println("가로 "+rect1.width+"cm, 세로 "+rect1.height+"cm 사각형의 넓이는 "+rect1.getArea()+"cm^2입니다.");

        Rectangle1 rect2=new Rectangle1(10);
        System.out.println("가로 "+rect2.width+"cm, 세로 "+rect2.height+"cm 사각형의 넓이는 "+rect2.getArea()+"cm^2입니다.");

        Rectangle1 rect3=new Rectangle1(10,20);
        System.out.println("가로 "+rect3.width+"cm, 세로 "+rect3.height+"cm 사각형의 넓이는 "+rect3.getArea()+"cm^2입니다.");
    }
}
