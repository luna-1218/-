package wvh1403_04;

public class Main {
    static class MusicPlayer {
        protected String song;
        protected String singer;

        public MusicPlayer(String song, String singer) {
            this.song = song;
            this.singer = singer;
        }

        public void play() {
            System.out.println(song + " - " + singer + "을(를) 재생합니다.");
        }
    }
    static class MP3Player extends MusicPlayer {
        private int size; // 용량(MB)

        public MP3Player(String song, String singer, int size) {
            super(song, singer);
            this.size = size;
        }

        @Override
        public void play() {
            System.out.println(
                    "MP3 파일로 '" + song + "(" + size + "MB) - " + singer + "'를 재생합니다."
            );
        }
    }
    static class StreamingPlayer extends MusicPlayer {
        private double time;

        public StreamingPlayer(String song, String singer, double time) {
            super(song, singer);
            this.time = time;
        }

        @Override
        public void play() {
            System.out.println(
                    "스트리밍으로 '" + song + "(" + time + "분) - " + singer + "'를 재생합니다."
            );
        }
    }

    public static void main(String[] args) {

        MP3Player mp3 = new MP3Player("Blue Valentine", "NMIXX", 30);
        StreamingPlayer streaming = new StreamingPlayer("Golden", "케데헌", 3.6);

        mp3.play();
        streaming.play();
    }
}
