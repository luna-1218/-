package wvh1403_08;
import java.util.ArrayList;
import java.util.Scanner;

class Book {
    protected String title;
    protected String author;
    protected int price;

    public Book(String title, String author, int price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
    public void printInfo() {
    }
}
class PrintedBook extends Book {
    private int pages;
    public PrintedBook(String title, String author, int price, int pages) {
        super(title, author, price);
        this.pages = pages;
    }
    @Override
    public void printInfo() {
        System.out.println("<<PRINTEDBOOK>>");
        System.out.println("제목 : " + title);
        System.out.println("저자 : " + author);
        System.out.println("가격 : " + price + "원");
        System.out.println("총 페이지 수 : " + pages + "쪽");
        System.out.println();
    }
}
class EBook extends Book {
    private double fileSize;
    public EBook(String title, String author, int price, double fileSize) {
        super(title, author, price);
        this.fileSize = fileSize;
    }
    @Override
    public void printInfo() {
        System.out.println("<<EBOOK>>");
        System.out.println("제목 : " + title);
        System.out.println("저자 : " + author);
        System.out.println("가격 : " + price + "원");
        System.out.println("파일크기 : " + fileSize + "MB");
        System.out.println();
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Book> list = new ArrayList<>();
        while (true) {
            System.out.print("구분(E: EBOOK, P: PRINTEDBOOK) : ");
            char type = sc.next().charAt(0);
            if (type != 'E' && type != 'e' && type != 'P' && type != 'p') {
                break;
            }
            sc.nextLine();

            System.out.print("제목 : ");
            String title = sc.nextLine();
            System.out.print("저자 : ");
            String author = sc.nextLine();
            System.out.print("가격 : ");
            int price = sc.nextInt();
            if (type == 'P' || type == 'p') {
                System.out.print("페이지 수 : ");
                int pages = sc.nextInt();
                list.add(new PrintedBook(title, author, price, pages));
            } else {
                System.out.print("파일크기 : ");
                double size = sc.nextDouble();
                list.add(new EBook(title, author, price, size));
            }
        }
        System.out.println();
        System.out.println("<<실행 결과>>");
        System.out.println();

        for (Book b : list) {
            b.printInfo();
        }
        sc.close();
    }
}
