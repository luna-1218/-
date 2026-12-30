import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javazoom.jl.player.Player;
import java.io.BufferedInputStream;
import java.io.FileInputStream;

class BGMPlayer3 {
    private Player player;
    private boolean loop = true;

    public void play(String path) {
        stop();
        loop = true;
        new Thread(() -> {
            try {
                while (loop) {
                    player = new Player(new BufferedInputStream(new FileInputStream(path)));
                    player.play();
                }
            } catch (Exception ignored) {}
        }).start();
    }

    public void stop() {
        loop = false;
        if (player != null) player.close();
    }
}

class RandomEffectPlayer3 {
    private final String[] paths = {
            "/Users/avery/Desktop/자바 방학 과제/손바닥1.mp3",
            "/Users/avery/Desktop/자바 방학 과제/손바닥2.mp3",
            "/Users/avery/Desktop/자바 방학 과제/손바닥3.mp3",
            "/Users/avery/Desktop/자바 방학 과제/손바닥4.mp3"
    };
    private final ArrayList<Player> players = new ArrayList<>();
    private volatile boolean running = true;

    public void start() {
        running = true;
        new Thread(() -> {
            try {
                while (running) {
                    for (String pth : paths) {
                        if (!running) break;
                        Player p = new Player(new BufferedInputStream(new FileInputStream(pth)));
                        players.add(p);
                        new Thread(() -> { try { p.play(); } catch (Exception ignored) {} }).start();
                        Thread.sleep(300);
                    }
                }
            } catch (Exception ignored) {}
        }).start();
    }

    public void stop() {
        running = false;
        for (Player p : players) {
            try { p.close(); } catch (Exception ignored) {}
        }
        players.clear();
    }
}

public class Door extends JFrame {

    JPanel currentCenterPanel;
    JLabel messageLabel;
    boolean hasChair = false;
    boolean chairRemoved = false;
    boolean rugChanged = false;
    BGMPlayer bgm = new BGMPlayer();

    void showMessage(String msg) { messageLabel.setText(msg); }

    /* ======================= 이미지 패널 ======================= */
    class ImagePanel extends JPanel {
        Image image;
        String path;
        String returnMirrorPath;

        final String DIARY =
                "/Users/avery/Desktop/자바 방학 과제/책상 위 책(일기).png";
        final String DIARY_1 =
                "/Users/avery/Desktop/자바 방학 과제/책상 위 책(일기1).png";

        final int NOTE_X = 365, NOTE_Y = 10, NOTE_W = 90, NOTE_H = 50;

        public ImagePanel(String path, boolean mirrorMode, String returnMirrorPath) {
            this.path = path;
            this.returnMirrorPath = returnMirrorPath;
            setLayout(null);
            image = new ImageIcon(path).getImage();

            JButton back = new JButton("←");
            back.setBounds(20, 20, 60, 40);
            back.addActionListener(e -> {
                if (returnMirrorPath != null)
                    switchCenter(new ImagePanel(returnMirrorPath, true, null));
                else
                    showRoom();
            });
            add(back);

            if (mirrorMode) {
                showMessage("의자를 놓으니 이제야 손이 닿는다. 쪽지 내용을 확인해볼까?");
                JButton note = new JButton();
                note.setBounds(NOTE_X, NOTE_Y, NOTE_W, NOTE_H);
                note.setOpaque(false);
                note.setContentAreaFilled(false);
                note.setBorderPainted(false);
                note.addActionListener(e ->
                        switchCenter(new ImagePanel(
                                "/Users/avery/Desktop/자바 방학 과제/쪽지(내용).gif",
                                false,
                                path))
                );
                add(note);
            }

            if (path.equals(DIARY)) {
                JButton right = new JButton();
                right.setBounds(500, 0, 550, 740);
                right.setOpaque(false);
                right.setContentAreaFilled(false);
                right.setBorderPainted(false);
                right.addActionListener(e ->
                        switchCenter(new ImagePanel(DIARY_1, false, null))
                );
                add(right);
            }

            if (path.equals(DIARY_1)) {
                JButton left = new JButton();
                left.setBounds(0, 0, 500, 740);
                left.setOpaque(false);
                left.setContentAreaFilled(false);
                left.setBorderPainted(false);
                left.addActionListener(e ->
                        switchCenter(new ImagePanel(DIARY, false, null))
                );
                add(left);
            }
        }

        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
        }
    }

    /* ======================= 키패드 입력 패널 ======================= */
    class KeypadPanel extends JPanel {
        Image bg;
        StringBuilder password = new StringBuilder();
        final String CORRECT = "5836";
        boolean unlocked = false;

        public KeypadPanel() {
            setLayout(null);
            setFocusable(true);
            requestFocusInWindow();

            bg = new ImageIcon(
                    "/Users/avery/Desktop/자바 방학 과제/키패드 (번호판).jpeg"
            ).getImage();

            showMessage("비밀번호: " + password);

            addKeyListener(new KeyAdapter() {
                @Override
                public void keyTyped(KeyEvent e) {
                    if (unlocked) return;

                    char c = e.getKeyChar();
                    if (Character.isDigit(c) && password.length() < 4) {
                        password.append(c);
                        showMessage("비밀번호: " + password);

                        if (password.length() == 4) {
                            if (password.toString().equals(CORRECT)) {
                                unlocked = true;
                                showMessage("키패드가 열렸습니다.");
                            } else {
                                showMessage("비밀번호가 틀렸다.");
                                password.setLength(0);
                            }
                        }
                    }
                }
            });
        }

        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
        }
    }

    /* ======================= 방 패널 ======================= */
    class RoomPanel extends JPanel {
        Image bg;
        public RoomPanel() {
            setLayout(null);
            if (rugChanged) {
                bg = new ImageIcon(
                        "/Users/avery/Desktop/자바 방학 과제/게임 배경(러그).jpeg"
                ).getImage();
            } else {
                bg = new ImageIcon(
                        chairRemoved
                                ? "/Users/avery/Desktop/자바 방학 과제/게임 배경(의자 없음).jpeg"
                                : "/Users/avery/Desktop/자바 방학 과제/게임 배경.jpeg"
                ).getImage();
            }
        }
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
        }
    }

    public Door() {
        setTitle("Trapped in Reverie");
        setSize(1050, 740);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        bgm.play("/Users/avery/Desktop/자바 방학 과제/1번방(ON TOP).mp3");

        messageLabel = new JLabel(" ");
        messageLabel.setPreferredSize(new Dimension(1050, 80));
        messageLabel.setBorder(BorderFactory.createTitledBorder("메시지"));
        add(messageLabel, BorderLayout.SOUTH);

        showRoom();
        setVisible(true);
    }

    void switchCenter(JPanel panel) {
        if (currentCenterPanel != null) remove(currentCenterPanel);
        currentCenterPanel = panel;
        add(currentCenterPanel, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    void showRoom() {
        RoomPanel room = new RoomPanel();
        switchCenter(room);

        /* ===== 키패드 버튼 ===== */
        JButton keypad = new JButton();
        keypad.setBounds(225, 270,40, 38);
        keypad.setOpaque(false);
        keypad.setContentAreaFilled(false);
        keypad.setBorderPainted(false);
        keypad.addActionListener(e ->
                switchCenter(new KeypadPanel())
        );
        room.add(keypad);

        /* ===== 문 버튼 ===== */
        JButton door = new JButton();
        door.setBounds(900, 200, 100, 200); // 위치와 크기 예시
        door.setOpaque(false);
        door.setContentAreaFilled(false);
        door.setBorderPainted(false);
        door.addActionListener(e -> {
            showMessage("문이 열렸다.");
            // 5초 후 엔딩 화면
            Timer timer = new Timer(5000, ev -> {
                switchCenter(new ImagePanel("/Users/avery/Desktop/자바 방학 과제/엔딩화면.png", false, null));
            });
            timer.setRepeats(false);
            timer.start();
        });
        room.add(door);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Room1::new);
    }
}
