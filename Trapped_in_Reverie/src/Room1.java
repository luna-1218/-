import java.util.Scanner;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javazoom.jl.player.Player;
import java.io.BufferedInputStream;
import java.io.FileInputStream;

class BGMPlayer {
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

class RandomEffectPlayer {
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

public class Room1 extends JFrame {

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

    /* ======================= 창문 효과 ======================= */
    class WindowEffectPanel extends JPanel {
        Image gif;
        float alpha = 1.0f;
        Timer fadeTimer;
        RandomEffectPlayer sound = new RandomEffectPlayer();

        public WindowEffectPanel() {
            gif = new ImageIcon("/Users/avery/Desktop/자바 방학 과제/창문(손자국).gif").getImage();
            setOpaque(false);
            sound.start();

            int duration = 6000, interval = 40;
            float delta = 1.0f / (duration / interval);

            fadeTimer = new Timer(interval, e -> {
                alpha -= delta;
                if (alpha <= 0f) {
                    alpha = 0f;
                    fadeTimer.stop();
                    sound.stop();
                    Container parent = getParent();
                    if (parent != null) {
                        parent.remove(this);
                        parent.repaint();
                    }
                }
                repaint();
            });
            fadeTimer.start();
        }

        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
            g2.drawImage(gif, 3, -80, 780, 700, this);
            g2.dispose();
        }
    }

    /* ======================= 달력 ======================= */
    class CalendarPanel extends JPanel {
        Image gif, clue;
        boolean showingGif = true;

        public CalendarPanel() {
            setLayout(null);
            gif = new ImageIcon("/Users/avery/Desktop/자바 방학 과제/달력 움짤.gif").getImage();
            clue = new ImageIcon("/Users/avery/Desktop/자바 방학 과제/달력(의미심장한 쪽지).png").getImage();

            JButton back = new JButton("←");
            back.setBounds(20, 20, 60, 40);
            back.addActionListener(e -> showRoom());
            add(back);

            JButton click = new JButton();
            click.setBounds(0, 0, 1050, 740);
            click.setOpaque(false);
            click.setContentAreaFilled(false);
            click.setBorderPainted(false);
            click.addActionListener(e -> {
                if (showingGif) {
                    showingGif = false;
                    repaint();
                }
            });
            add(click);
        }

        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(showingGif ? gif : clue, 0, 0, getWidth(), getHeight(), this);
        }
    }

    public Room1() {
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

        JButton window = new JButton();
        window.setBounds(0, 130, 100, 125);
        window.setOpaque(false);
        window.setContentAreaFilled(false);
        window.setBorderPainted(false);
        window.addActionListener(e -> {
            WindowEffectPanel effect = new WindowEffectPanel();
            effect.setBounds(0, 50, 1050, 1000);
            room.add(effect);
            room.repaint();
        });
        room.add(window);

        JButton calendar = new JButton();
        calendar.setBounds(690, 110, 120, 125);
        calendar.setOpaque(false);
        calendar.setContentAreaFilled(false);
        calendar.setBorderPainted(false);
        calendar.addActionListener(e -> switchCenter(new CalendarPanel()));
        room.add(calendar);

        JButton clock = new JButton();
        clock.setBounds(140, 60, 120, 90);
        clock.setOpaque(false);
        clock.setContentAreaFilled(false);
        clock.setBorderPainted(false);
        clock.addActionListener(e ->
                switchCenter(new ImagePanel(
                        "/Users/avery/Desktop/자바 방학 과제/시계(확대).png",
                        false,
                        null))
        );
        room.add(clock);

        JButton mirror = new JButton();
        mirror.setBounds(420, 100, 170, 320);
        mirror.setOpaque(false);
        mirror.setContentAreaFilled(false);
        mirror.setBorderPainted(false);
        mirror.addActionListener(e -> {
            if (hasChair)
                switchCenter(new ImagePanel(
                        "/Users/avery/Desktop/자바 방학 과제/거울.png",
                        true,
                        null));
            else
                showMessage("쪽지가 너무 위에 있어서 팔이 안 닿는다.");
        });
        room.add(mirror);

        if (!chairRemoved) {
            JButton chair = new JButton();
            chair.setBounds(815, 360, 120, 120);
            chair.setOpaque(false);
            chair.setContentAreaFilled(false);
            chair.setBorderPainted(false);
            chair.addActionListener(e -> {
                hasChair = true;
                chairRemoved = true;
                showMessage("의자를 획득했다.");
                showRoom();
            });
            room.add(chair);
        }

        JButton letter = new JButton();
        letter.setBounds(723, 275, 100, 65);
        letter.setOpaque(false);
        letter.setContentAreaFilled(false);
        letter.setBorderPainted(false);
        letter.addActionListener(e ->
                switchCenter(new ImagePanel(
                        "/Users/avery/Desktop/자바 방학 과제/편지(내용).gif",
                        false,
                        null))
        );
        room.add(letter);

        JButton book = new JButton();
        book.setBounds(860, 265, 110, 60);
        book.setOpaque(false);
        book.setContentAreaFilled(false);
        book.setBorderPainted(false);
        book.addActionListener(e ->
                switchCenter(new ImagePanel(
                        "/Users/avery/Desktop/자바 방학 과제/책상 위 책(일기).png",
                        false,
                        null))
        );
        room.add(book);

        JButton rug = new JButton();
        rug.setBounds(150, 400, 470, 120);
        rug.setOpaque(false);
        rug.setContentAreaFilled(false);
        rug.setBorderPainted(false);
        rug.addActionListener(e -> {
            rugChanged = true;
            showMessage("러그를 들춰봤다.");
            showRoom();
        });
        room.add(rug);

        /* ===== 키패드 ===== */
        JButton keypad = new JButton();
        keypad.setBounds(225, 270,40, 38);
        keypad.setOpaque(false);
        keypad.setContentAreaFilled(false);
        keypad.setBorderPainted(false);
        keypad.addActionListener(e ->
                switchCenter(new ImagePanel(
                        "/Users/avery/Desktop/자바 방학 과제/키패드 (번호판).jpeg",
                        false,
                        null))
        );
        room.add(keypad);

        /* ===== 자물쇠 ===== */
        JButton lock = new JButton();
        lock.setBounds(180, 290, 80, 40);
        lock.setOpaque(false);
        lock.setContentAreaFilled(false);
        lock.setBorderPainted(false);
        lock.addActionListener(e ->
                switchCenter(new ImagePanel(
                        "/Users/avery/Desktop/자바 방학 과제/자물쇠(0000).jpeg",
                        false,
                        null))
        );
        room.add(lock);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Room1::new);
    }
}
