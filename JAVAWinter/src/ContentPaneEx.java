//2026.01.06
import javax.swing.*;
import java.awt.*;
public class ContentPaneEx extends JFrame {
    public ContentPaneEx(){
        setTitle("ContentPane과 JFrame");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Container containerPane = getContentPane();
        containerPane.setBackground(Color.ORANGE);
        containerPane.setLayout(new FlowLayout());

        containerPane.add(new JButton("OK"));
        containerPane.add(new JButton("Cancel"));
        containerPane.add(new JButton("Ignore"));

        setSize(300,150);
        setVisible(true);
    }
    public static void main(String[] args) {
        new ContentPaneEx();
    }
}
