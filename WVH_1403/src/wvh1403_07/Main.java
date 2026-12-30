package wvh1403_07;

class Book {
    private String title;
    private String author;
    private int price;

    Book(String title, String author, int price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
    void printInfo() {
        System.out.println("제목 : " + title);
        System.out.println("저자 : " + author);
        System.out.println("가격 : " + price + "원");
    }
}
class EBook extends Book {
    private double fileSize;
    EBook(String title, String author, int price, double fileSize) {
        super(title, author, price);
        this.fileSize = fileSize;
    }
    void printInfo() {
        System.out.println("<<EBOOK>>");
        super.printInfo();
        System.out.println("파일크기 : " + fileSize + "MB");
    }
}
class PrintedBook extends Book {
    private int pageCount;
    PrintedBook(String title, String author, int price, int pageCount) {
        super(title, author, price);
        this.pageCount = pageCount;
    }
    void printInfo() {
        System.out.println("<<PRINTEDBOOK>>");
        super.printInfo();
        System.out.println("총 페이지 수 : " + pageCount + "쪽");
    }
}
public class Main {
    public static void main(String[] args) {
        EBook ebook1 = new EBook(
                "자바 프로그래밍",
                "정미림",
                27000,
                2.5
        );
        PrintedBook book1 = new PrintedBook(
                "알고리즘",
                "백장미",
                20000,
                350
        );
        EBook ebook2 = new EBook(
                "새의 선물",
                "은희경",
                14400,
                1.35
        );
        PrintedBook book2 = new PrintedBook(
                "위대한 개츠비",
                "F. 스콧 피츠제럴드",
                7700,
                288
        );
        ebook1.printInfo();
        System.out.println();
        book1.printInfo();
        System.out.println();
        ebook2.printInfo();
        System.out.println();
        book2.printInfo();
    }
}
