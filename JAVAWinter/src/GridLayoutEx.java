//2026.01.06
import javax.swing.*;
import java.awt.*;
public class GridLayoutEx extends JFrame {
    public GridLayoutEx(){
        setTitle("GridLayout Sample");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        GridLayout grid = new GridLayout(5,2);
        grid.setVgap(5);

        Container c =getContentPane();
        c.setLayout(grid);
        c.add(new JLabel(" 이름"));
        c.add(new JTextField(""));
        c.add(new JLabel(" 학번"));
        c.add(new JTextField(""));
        c.add(new JLabel(" 학과"));
        c.add(new JTextField(""));
        c.add(new JLabel(" 과목"));
        c.add(new JTextField(""));

        c.add(new JButton("입력"));
        c.add(new JButton("검색"));

        setSize(300,300);
        setVisible(true);

    }
    public static void main(String[] args) {
        new GridLayoutEx();
    }
}
