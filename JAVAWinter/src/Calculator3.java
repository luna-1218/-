//2026.01.06
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Calculator3 extends JFrame implements ActionListener {

    JTextField display;
    String operator ="";
    double num1=0;

    public Calculator3(){
        setTitle("GUI 계산기");
        setSize(300,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        display = new JTextField();
        display.setFont(new Font("Arial",Font.BOLD,24));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        add(display,BorderLayout.NORTH);

        JPanel panel =new JPanel();
        panel.setLayout(new GridLayout(4,4,5,5));
        String[] buttons={
                "7","8","9","/",
                "4","5","6","*",
                "1","2","3","-",
                "C","0","=","+"
        };
        for(String text: buttons){
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial",Font.BOLD,18));
            btn.addActionListener(this);
            panel.add(btn);
        }
        add(panel,BorderLayout.CENTER);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e){
        String input =e.getActionCommand();

        if(input.matches("[0-9]")){
            display.setText(display.getText()+input);
        } else if (input.equals("C")) {
            display.setText("");
            operator ="";
            num1=0;
        } else if (input.matches("[+\\-*/]")) {
            num1= Double.parseDouble(display.getText());
            operator = input;
            display.setText("");
        } else if (input.equals("=")) {
            double num2= Double.parseDouble(display.getText());
            double result = 0;
            switch (operator){
                case"+": result = num1+num2;break;
                case"-": result = num1-num2;break;
                case"*": result = num1*num2;break;
                case"/":
                    if (num2==0){
                        display.setText("Error");
                        return;
                    }
                    result = num1/num2;
                    break;
                }
                display.setText(String.valueOf(result));
            }
        }
        public static void main(String[] args) {
            new Calculator3();
    }
}
