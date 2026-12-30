package wvh1403_01;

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
    static class Line {
        private Point p1;
        private Point p2;

        public Line(Point p1, Point p2) {
            this.p1 = p1;
            this.p2 = p2;
        }
        public double getLength() {
            int xDiff = p1.getX() - p2.getX();
            int yDiff = p1.getY() - p2.getY();
            return Math.sqrt(xDiff * xDiff + yDiff * yDiff);
        }
        @Override
        public String toString() {
            return "두 점 (" + p1.getX() + ", " + p1.getY() + "), ("
                    + p2.getX() + ", " + p2.getY()
                    + ") 사이의 선의 길이는 " + getLength();
        }
    }

    public static void main(String[] args) {
        Point p1 = new Point(-2, 10);
        Point p2 = new Point(16, 18);
        Line l1 = new Line(p1, p2);
        System.out.println(l1);

        Point p3 = new Point(12, 12);
        Point p4 = new Point(-1, -3);
        Line l2 = new Line(p3, p4);
        System.out.println(l2);

        Point p5 = new Point(6, 0);
        Point p6 = new Point(-4, 9);
        Line l3 = new Line(p5, p6);
        System.out.println(l3);

        Point p7 = new Point(2, 9);
        Point p8 = new Point(-12, 4);
        Line l4 = new Line(p7, p8);
        System.out.println(l4);
    }
}
