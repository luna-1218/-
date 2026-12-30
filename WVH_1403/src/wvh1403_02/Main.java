package wvh1403_02;

public class Main {
    static class Point {
        private int x;
        private int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int getX() { return x; }
        public int getY() { return y; }
    }
    static class Rect {
        private Point p1;
        private Point p2;

        public Rect(Point p1, Point p2) {
            this.p1 = p1;
            this.p2 = p2;
        }
        public double getArea() {
            int width = Math.abs(p1.getX() - p2.getX());
            int height = Math.abs(p1.getY() - p2.getY());
            return width * height;
        }
        @Override
        public String toString() {
            return "두 점 (" + p1.getX() + ", " + p1.getY() + "), ("
                    + p2.getX() + ", " + p2.getY()
                    + ")으로 만들어지는 직사각형의 면적은 " + getArea();
        }
    }

    public static void main(String[] args) {
        Rect r1 = new Rect(new Point(-2, -11), new Point(4, 7));
        System.out.println(r1);
        Rect r2 = new Rect(new Point(19, 8), new Point(2, -11));
        System.out.println(r2);
        Rect r3 = new Rect(new Point(16, 2), new Point(0, -5));
        System.out.println(r3);
        Rect r4 = new Rect(new Point(5, 3), new Point(-6, -14));
        System.out.println(r4);
    }
}
