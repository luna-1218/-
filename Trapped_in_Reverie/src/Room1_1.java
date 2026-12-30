//import javax.swing.*;
//
//import java.awt.Image;
//import java.awt.Graphics;
//import java.awt.Graphics2D;
//import java.awt.AlphaComposite;
//import java.awt.BorderLayout;
//import java.awt.Dimension;
//import java.awt.Container;
//
//import javazoom.jl.player.Player;
//import java.io.BufferedInputStream;
//import java.io.FileInputStream;
//
//import java.util.Random;
//import java.util.List;
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.Collections;
//
///* ======================================================
//   배경 음악 플레이어
// ====================================================== */
//class BGMPlayer1 {
//    private Player player;
//    private Thread thread;
//    private boolean loop = true;
//
//    public void play(String path) {
//        stop();
//        loop = true;
//
//        thread = new Thread(() -> {
//            try {
//                while (loop) {
//                    BufferedInputStream bis =
//                            new BufferedInputStream(new FileInputStream(path));
//                    player = new Player(bis);
//                    player.play();
//                }
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        });
//        thread.start();
//    }
//
//    public void stop() {
//        loop = false;
//        if (player != null) player.close();
//    }
//}
//
///* ======================================================
//   손바닥 랜덤 효과음 플레이어
// ====================================================== */
//class RandomEffectPlayer1 {
//
//    private final String[] paths = {
//            "/Users/avery/Desktop/자바 방학 과제/손바닥 효과음1.mp3",
//            "/Users/avery/Desktop/자바 방학 과제/손바닥 효과음2.mp3",
//            "/Users/avery/Desktop/자바 방학 과제/손바닥 효과음3.mp3",
//            "/Users/avery/Desktop/자바 방학 과제/손바닥 효과음4.mp3"
//    };
//
//    private final List<Player> players = new ArrayList<>();
//    private volatile boolean running = true;
//
//    public void start() {
//        running = true;
//
//        new Thread(() -> {
//            Random rand = new Random();
//
//            while (running) {
//                try {
//                    int count = 2 + rand.nextInt(3);
//                    List<String> list = new ArrayList<>(Arrays.asList(paths));
//                    Collections.shuffle(list);
//
//                    for (int i = 0; i < count; i++) {
//                        if (!running) break;
//
//                        String path = list.get(i);
//                        Player p = new Player(
//                                new BufferedInputStream(new FileInputStream(path))
//                        );
//
//                        synchronized (players) {
//                            players.add(p);
//                        }
//
//                        new Thread(() -> {
//                            try { p.play(); } catch (Exception ignored) {}
//                        }).start();
//
//                        Thread.sleep(300 + rand.nextInt(500));
//                    }
//                } catch (Exception ignored) {}
//            }
//        }).start();
//    }
//
//    public void stop() {
//        running = false;
//        synchronized (players) {
//            for (Player p : players) {
//                try { p.close(); } catch (Exception ignored) {}
//            }
//            players.clear();
//        }
//    }
//}
//
//public class Room1_1 extends JFrame {
//    JPanel inventoryPanel;
//    JPanel currentCenterPanel;
//    BGMPlayer2 bgm = new BGMPlayer2();
//
//    /* ======================================================
//       공용 확대 이미지 패널 (시계 / 거울)
//     ====================================================== */
//    class ImagePanel extends JPanel {
//        Image image;
//
//        public ImagePanel(String path) {
//            image = new ImageIcon(path).getImage();
//            setLayout(null);
//
//            JButton back = new JButton("←");
//            back.setBounds(20, 20, 60, 40);
//            back.addActionListener(e -> showRoom());
//            add(back);
//        }
//
//        @Override
//        protected void paintComponent(Graphics g) {
//            super.paintComponent(g);
//            g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
//        }
//    }
//
//    /* ======================================================
//       방 패널
//     ====================================================== */
//    class RoomPanel extends JPanel {
//        Image background;
//
//        public RoomPanel() {
//            background = new ImageIcon(
//                    "/Users/avery/Desktop/자바 방학 과제/게임 배경.png"
//            ).getImage();
//            setLayout(null);
//        }
//
//        @Override
//        protected void paintComponent(Graphics g) {
//            super.paintComponent(g);
//            g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
//        }
//    }
//
//    /* ======================================================
//       창문 손바닥 효과 패널
//     ====================================================== */
//    class WindowEffectPanel extends JPanel {
//
//        Image gif;
//        float alpha = 1.0f;
//        Timer fadeTimer;
//        RandomEffectPlayer2 sound = new RandomEffectPlayer2();
//
//        public WindowEffectPanel() {
//            gif = new ImageIcon(
//                    "/Users/avery/Desktop/자바 방학 과제/창문(손자국).gif"
//            ).getImage();
//
//            setOpaque(false);
//            sound.start();
//
//            int duration = 6000;
//            int interval = 40;
//            float delta = 1.0f / (duration / interval);
//
//            fadeTimer = new Timer(interval, e -> {
//                alpha -= delta;
//
//                if (alpha <= 0f) {
//                    alpha = 0f;
//                    fadeTimer.stop();
//                    sound.stop();
//
//                    Container parent = getParent();
//                    if (parent != null) {
//                        parent.remove(this);
//                        parent.repaint();
//                    }
//                }
//                repaint();
//            });
//            fadeTimer.start();
//        }
//
//        @Override
//        protected void paintComponent(Graphics g) {
//            super.paintComponent(g);
//            Graphics2D g2 = (Graphics2D) g.create();
//            g2.setComposite(
//                    AlphaComposite.getInstance(
//                            AlphaComposite.SRC_OVER, alpha
//                    )
//            );
//            g2.drawImage(gif, 3, -80, 780, 700, this);
//            g2.dispose();
//        }
//    }
//
//    /* ======================================================
//       달력 패널 (❗절대 수정 안 함❗)
//     ====================================================== */
//    class CalendarPanel extends JPanel {
//
//        Image gif;
//        Image clue;
//        boolean showingGif = true;
//
//        public CalendarPanel() {
//            gif = new ImageIcon(
//                    "/Users/avery/Desktop/자바 방학 과제/달력 움짤.gif"
//            ).getImage();
//
//            clue = new ImageIcon(
//                    "/Users/avery/Desktop/자바 방학 과제/달력(의미심장한 쪽지).png"
//            ).getImage();
//
//            setLayout(null);
//
//            JButton back = new JButton("←");
//            back.setBounds(20, 20, 60, 40);
//            back.addActionListener(e -> showRoom());
//            add(back);
//
//            JButton click = new JButton();
//            click.setBounds(0, 0, 1050, 740);
//            click.setOpaque(false);
//            click.setContentAreaFilled(false);
//            click.setBorderPainted(false);
//
//            click.addActionListener(e -> {
//                if (showingGif) {
//                    showingGif = false;
//                    repaint();
//                }
//            });
//            add(click);
//        }
//
//        @Override
//        protected void paintComponent(Graphics g) {
//            super.paintComponent(g);
//            g.drawImage(
//                    showingGif ? gif : clue,
//                    0, 0, getWidth(), getHeight(), this
//            );
//        }
//    }
//
//    /* ======================================================
//       생성자
//     ====================================================== */
//    public Room1_1() {
//        setTitle("Trapped in Reverie");
//        setSize(1050, 740);
//        setResizable(false);
//        setDefaultCloseOperation(EXIT_ON_CLOSE);
//        setLayout(new BorderLayout());
//
//        inventoryPanel = new JPanel();
//        inventoryPanel.setPreferredSize(new Dimension(1050, 100));
//        inventoryPanel.setBorder(BorderFactory.createTitledBorder("인벤토리"));
//        add(inventoryPanel, BorderLayout.SOUTH);
//
//        bgm.play(
//                "/Users/avery/Desktop/자바 방학 과제/1번방(ON TOP).mp3"
//        );
//
//        showRoom();
//        setVisible(true);
//    }
//
//    /* ======================================================
//       화면 전환
//     ====================================================== */
//    void switchCenter(JPanel panel) {
//        if (currentCenterPanel != null) remove(currentCenterPanel);
//        currentCenterPanel = panel;
//        add(currentCenterPanel, BorderLayout.CENTER);
//        revalidate();
//        repaint();
//    }
//
//    void showRoom() {
//        RoomPanel room = new RoomPanel();
//        switchCenter(room);
//        createHotspots(room);
//    }
//
//    void showCalendar() {
//        switchCenter(new CalendarPanel());
//    }
//
//    void showImage(String path) {
//        switchCenter(new ImagePanel(path));
//    }
//
//    /* ======================================================
//       핫스팟
//     ====================================================== */
//    void createHotspots(RoomPanel room) {
//
//        // 창문
//        JButton window = new JButton();
//        window.setBounds(0, 130, 100, 125);
//        window.setOpaque(false);
//        window.setContentAreaFilled(false);
//        window.setBorderPainted(false);
//        window.addActionListener(e -> {
//            WindowEffectPanel effect = new WindowEffectPanel();
//            effect.setBounds(0, 50, 1050, 1000);
//            room.add(effect);
//            room.repaint();
//        });
//        room.add(window);
//
//        // 달력 (원래대로)
//        JButton calendar = new JButton();
//        calendar.setBounds(720, 150, 120, 170);
//        calendar.setOpaque(false);
//        calendar.setContentAreaFilled(false);
//        calendar.setBorderPainted(false);
//        calendar.addActionListener(e -> showCalendar());
//        room.add(calendar);
//
//        // 시계
//        JButton clock = new JButton();
//        clock.setBounds(300, 120, 120, 120); // ← 위치 조절 여기
//        clock.setOpaque(false);
//        clock.setContentAreaFilled(false);
//        clock.setBorderPainted(false);
//        clock.addActionListener(e ->
//                showImage("/Users/avery/Desktop/자바 방학 과제/시계 확대.png")
//        );
//        room.add(clock);
//
//        // 거울
//        JButton mirror = new JButton();
//        mirror.setBounds(500, 100, 140, 220); // ← 위치 조절 여기
//        mirror.setOpaque(false);
//        mirror.setContentAreaFilled(false);
//        mirror.setBorderPainted(false);
//        mirror.addActionListener(e ->
//                showImage("/Users/avery/Desktop/자바 방학 과제/거울 확대.png")
//        );
//        room.add(mirror);
//    }
//
//    public static void main(String[] args) {
//        new Room1();
//    }
//}
