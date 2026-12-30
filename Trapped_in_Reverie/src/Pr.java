import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Pr extends JFrame {

    JPanel currentCenterPanel;
    JLabel messageLabel;

    ArrayList<String> items = new ArrayList<>();
    String selectedItem = null;
    boolean hasChair = false;

    void showMessage(String msg) {
        messageLabel.setText(msg);
    }

    class ImagePanel extends JPanel {
        Image image;
        public ImagePanel(String path) {
            image = new ImageIcon(path).getImage();
            setLayout(null);
            JButton back = new JButton("←");
            back.setBounds(20, 20, 60, 40);
            back.addActionListener(e -> showRoom());
            add(back);
        }
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
        }
    }

    class RoomPanel extends JPanel {
        Image bg = new ImageIcon("/Users/avery/Desktop/자바 방학 과제/image.jpg").getImage();
        public RoomPanel() {
            setLayout(null);
            setFocusable(true);
            requestFocusInWindow();
        }
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
        }
    }

    public Pr() {
        setTitle("Trapped in Reverie");
        setSize(1050, 740);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        messageLabel = new JLabel(" ");
        messageLabel.setPreferredSize(new Dimension(1050, 80));
        messageLabel.setBorder(BorderFactory.createTitledBorder("메시지"));
        add(messageLabel, BorderLayout.SOUTH);

        addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                int key = e.getKeyCode();
                if (key >= KeyEvent.VK_1 && key <= KeyEvent.VK_4) {
                    int index = key - KeyEvent.VK_1;
                    if (index < items.size()) {
                        selectedItem = items.get(index);
                        showMessage("선택된 아이템: " + selectedItem);
                    }
                }
            }
        });
        setFocusable(true);
        requestFocusInWindow();

        showRoom();
        setVisible(true);
    }

    void switchCenter(JPanel panel) {
        if (currentCenterPanel != null) remove(currentCenterPanel);
        currentCenterPanel = panel;
        add(currentCenterPanel, BorderLayout.CENTER);
        revalidate();
        repaint();
        currentCenterPanel.requestFocusInWindow();
    }

    void showRoom() {
        RoomPanel room = new RoomPanel();
        switchCenter(room);
        createHotspots(room);
    }

    void showImage(String path) { switchCenter(new ImagePanel(path)); }

    void createHotspots(RoomPanel room) {

        // ===== 의자 =====
        JButton chair = new JButton();
        chair.setBounds(180, 360, 180, 200);
        chair.setOpaque(false);
        chair.setContentAreaFilled(false);
        chair.setBorderPainted(false);
        chair.addActionListener(e -> {
            hasChair = true;
            items.add("의자");
            showMessage("의자를 획득했다. (키 1~4로 선택)");
            room.remove(chair);
            ((RoomPanel) currentCenterPanel).bg =
                    new ImageIcon("/Users/avery/Desktop/자바 방학 과제/image_no_chair.jpg").getImage();
            currentCenterPanel.repaint();
        });
        room.add(chair);

        // ===== 쪽지 =====
        JButton note = new JButton();
        note.setBounds(300, 200, 80, 80);
        note.setOpaque(false);
        note.setContentAreaFilled(false);
        note.setBorderPainted(false);
        note.addActionListener(e -> {
            items.add("쪽지");
            showMessage("쪽지를 획득했다.");
            note.setVisible(false);
        });
        room.add(note);

        // ===== 편지 =====
        JButton letter = new JButton();
        letter.setBounds(420, 260, 100, 80);
        letter.setOpaque(false);
        letter.setContentAreaFilled(false);
        letter.setBorderPainted(false);
        letter.addActionListener(e -> {
            items.add("편지");
            showMessage("편지를 획득했다.");
            letter.setVisible(false);
        });
        room.add(letter);

        // ===== 뱃지 =====
        JButton badge = new JButton();
        badge.setBounds(650, 280, 60, 60);
        badge.setOpaque(false);
        badge.setContentAreaFilled(false);
        badge.setBorderPainted(false);
        badge.addActionListener(e -> {
            items.add("뱃지");
            showMessage("뱃지를 획득했다.");
            badge.setVisible(false);
        });
        room.add(badge);

        // ===== 거울 =====
        JButton mirror = new JButton();
        mirror.setBounds(520, 140, 160, 380);
        mirror.setOpaque(false);
        mirror.setContentAreaFilled(false);
        mirror.setBorderPainted(false);
        mirror.addActionListener(e -> {
            if (hasChair) {
                showImage("/Users/avery/Desktop/자바 방학 과제/거울.png");
            } else {
                showMessage("쪽지가 너무 위에 있어서 팔이 안 닿는다. 키를 키울 무언가가 필요하다.");
            }
        });
        room.add(mirror);

        // ===== 창문 버튼 (원래 코드 그대로) =====
        JButton window = new JButton();
        window.setBounds(0, 100, 120, 160);
        window.setOpaque(false);
        window.setContentAreaFilled(false);
        window.setBorderPainted(false);
        window.addActionListener(e -> {
            showImage("/Users/avery/Desktop/자바 방학 과제/창문(손자국).gif");
        });
        room.add(window);

        // ===== 달력 버튼 (원래 코드 그대로) =====
        JButton calendar = new JButton();
        calendar.setBounds(720, 150, 120, 170);
        calendar.setOpaque(false);
        calendar.setContentAreaFilled(false);
        calendar.setBorderPainted(false);
        calendar.addActionListener(e ->
                showImage("/Users/avery/Desktop/자바 방학 과제/달력.gif"));
        room.add(calendar);

        // ===== 시계 버튼 (원래 코드 그대로) =====
        JButton clock = new JButton();
        clock.setBounds(140, 60, 120, 90);
        clock.setOpaque(false);
        clock.setContentAreaFilled(false);
        clock.setBorderPainted(false);
        clock.addActionListener(e ->
                showImage("/Users/avery/Desktop/자바 방학 과제/시계.gif"));
        room.add(clock);
    }

    public static void main(String[] args) { new Room1(); }
}
