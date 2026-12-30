import javax.swing.*;
//눈 움직이기 테스트용
public class GifExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("GIF Test");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ImageIcon gif = new ImageIcon("/Users/avery/Desktop/자바 방학 과제/달력 움짤.gif"); // 경로
        JLabel label = new JLabel(gif);

        frame.add(label);
        frame.pack();
        frame.setVisible(true);
    }
}
