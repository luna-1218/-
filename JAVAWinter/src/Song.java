//2026.01.05
public class Song {
    private String title;
    private String singer;
    private int year;
    private String country;

    public Song(String title, String singer, int year, String country) {
        this.title = title;
        this.singer = singer;
        this.year = year;
        this.country = country;
    }

    public void show() {
        System.out.println(year + "년 " + country + "의 " + singer + "이 부른 " + title);
    }
        public static void main(String[] args) {
            Song song = new Song("let me drown", "허현준", 2022, "한국");
            song.show();
    }
}