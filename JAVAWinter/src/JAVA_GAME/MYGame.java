//2026.01.07
package JAVA_GAME;
import java.util.*;

public class MYGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        Map<String, Map<String, String>> continentCapitals = new HashMap<>();

        //아시아
        Map<String, String> asia = new HashMap<>();
        asia.put("네팔", "카트만두");
        asia.put("대한민", "서울");
        asia.put("동티모르", "딜리");
        asia.put("라오스", "비엔티안");
        asia.put("레바논", "베이루트");
        asia.put("말레이시아", "쿠알라룸푸르");
        asia.put("몰디브", "말레");
        asia.put("몽골", "올란바토르");
        asia.put("미얀마", "네피도");
        asia.put("바레인", "마나마");
        asia.put("방글라데시", "다카");
        asia.put("베트남", "하노이");
        asia.put("부탄", "팀푸");
        asia.put("북한", "평양");
        asia.put("브루나이", "반다르스리브가완");
        asia.put("사우디아라비아", "리야드");
        asia.put("스리랑카", "콜롬보");
        asia.put("시리아", "다마스쿠스");
        asia.put("싱가포르", "싱가포르");
        asia.put("아랍에미리트", "아부디바");
        asia.put("아르메니아", "예레반");
        asia.put("아제르바이잔", "바쿠");
        asia.put("아프가니스탄", "카불");
        asia.put("예멘", "사나");
        asia.put("오만", "무스카트");
        asia.put("요르단", "암만");
        asia.put("우즈베키스탄", "타슈켄트");
        asia.put("이라크", "바그다드");
        asia.put("이란", "테헤란");
        asia.put("이스라엘", "예루살렘");
        asia.put("인도", "뉴델리");
        asia.put("인도네시아", "자카르타");
        asia.put("일본", "도쿄");
        asia.put("조지아", "트빌리시");
        asia.put("중국", "베이징");
        asia.put("카자흐스탄", "아스타나");
        asia.put("카타르", "도하");
        asia.put("캄보디아", "프놈펜");
        asia.put("쿠웨이트", "쿠웨이트");
        asia.put("키르기스스탄", "비슈케크");
        asia.put("태국", "방콕");
        asia.put("타지키스탄", "두샨베");
        asia.put("투르크메니스탄", "아슈하바트");
        asia.put("튀르키예", "앙카라");
        asia.put("파키스탄", "카트만두");
        asia.put("이슬라마바드", "팔레스타인");
        asia.put("알 쿠드스(예루살림)", "라말라");//행정 수도
        asia.put("필리핀", "마닐라");
        continentCapitals.put("아시아", asia);

        //유럽
        Map<String, String> europe = new HashMap<>();
        europe.put("그리스", "아테네");
        europe.put("네델란드", "암스테르담");
        europe.put("노르웨이", "오슬로");
        europe.put("덴마크", "코펜하겐");
        europe.put("독일", "베틀린");
        europe.put("라트비아", "리가");
        europe.put("러시아", "모스크바");
        europe.put("루마니아", "부쿠레슈티");
        europe.put("록셈부르크", "록셈부르크");
        europe.put("리투아니아", "빌뉴스");
        europe.put("리히텐슈타인", "파두츠");
        europe.put("모나코", "모나코");
        europe.put("몬테네그로", "폭드고리차");
        europe.put("몰도바", "키시너우");
        europe.put("몰타", "발레타");
        europe.put("바티칸", "바티칸");
        europe.put("벨기에", "브뤼셀");
        europe.put("벨라루스", "민스크");
        europe.put("보스니아 헤르체고비나", "사라예보");
        europe.put("북마케도니아", "스코페");
        europe.put("불가리아", "소피아");
        europe.put("산마리노", "산마리노");
        europe.put("세르비아", "베오그라드");
        europe.put("슬로바키아", "브라티슬라바");
        europe.put("슬로베니아", "류블랴나");
        europe.put("스웨덴", "스톡홀름");
        europe.put("스위스", "베른");
        europe.put("스페인", "마드리드");
        europe.put("아이슬란드", "레이캬비크");
        europe.put("아일랜드", "더블린");
        europe.put("안도라", "안도라라베야");
        europe.put("알바니아", "니라나");
        europe.put("영국", "런던");
        europe.put("에스토니아", "탈린");
        europe.put("오스트리아", "빈");
        europe.put("우크라이나", "키이우");
        europe.put("이탈리아", "로마");
        europe.put("체코", "프라하");
        europe.put("크로아티아", "자그레브");
        europe.put("키프로스", "니코시아");
        europe.put("포르투갈", "리스본");
        europe.put("폴란드", "바르샤브");
        europe.put("프랑스", "파리");
        europe.put("핀란드", "헬싱키");
        europe.put("헝가리", "부다페스트");
        continentCapitals.put("유럽", europe);

        //아프리카
        Map<String, String> Africa = new HashMap<>();
        Africa.put("가나", "아크라");
        Africa.put("가봉", "리브르빌");
        Africa.put("감비아", "반줄");
        Africa.put("기니", "코나크리");
        Africa.put("기니비사우", "비사우");
        Africa.put("나미비아", "빈트후크");
        Africa.put("남수단", "주바");
        Africa.put("남아프리카 공화국", "프리토리아");
        Africa.put("나이지리아", "아부자");
        Africa.put("니제르", "니아메");
        Africa.put("라이베리아", "몬로비아");
        Africa.put("레소토", "마세루");
        Africa.put("르완다", "키갈리");
        Africa.put("리비아", "트리폴리");
        Africa.put("마다가스카르", "안타나나리보");
        Africa.put("말라위", "릴롱궤");
        Africa.put("말리", "바마코");
        Africa.put("모로코", "라바트");
        Africa.put("모리셔스", "포트루이스");
        Africa.put("모리타니", "누악쇼트");
        Africa.put("모잠비크", "마푸투");
        Africa.put("베냉", "포르토노보");
        Africa.put("보츠와니", "가보로네");
        Africa.put("부룬디", "기테가");
        Africa.put("부르키나파소", "오가두구");
        Africa.put("상투메 프린시페", "상투메");
        Africa.put("세네갈", "다카르");
        Africa.put("세이셀", "빅토리아");
        Africa.put("소말리아", "모가디슈");
        Africa.put("수단", "하르툼");
        Africa.put("시에라리온", "프리타운");
        Africa.put("알제리", "알제");
        Africa.put("앙골라", "루안다");
        Africa.put("에리트레아", "아스마라");
        Africa.put("에스와티니", "음바바네");
        Africa.put("에티오피아", "아디스아바바");
        Africa.put("우간다", "캄팔라");
        Africa.put("이집트", "카이로");
        Africa.put("잠비아", "루사카");
        Africa.put("적도 기니", "말라보");
        Africa.put("중앙아프리카공화국", "방기");
        Africa.put("지부티", "지부티");
        Africa.put("짐바브웨", "하라레");
        Africa.put("차드", "은자메나");
        Africa.put("카메론", "야운데");
        Africa.put("카보베르데", "프라이라");
        Africa.put("케냐", "나이로비");
        Africa.put("코모로", "모로니");
        Africa.put("코트디부아르", "야무수크로");
        Africa.put("콩코 공화국", "브라지빌");
        Africa.put("콩고민주공화국", "킨샤사");
        Africa.put("탄지니아", "도도마");
        Africa.put("토고", "로메");
        Africa.put("튀니지", "튀니스");
        continentCapitals.put("아프리카", Africa);

        //북아메리카
        Map<String, String> northAmerica = new HashMap<>();
        northAmerica.put("그레나다", "세인트조지스");
        northAmerica.put("과테말라", "콰테말라시티");
        northAmerica.put("니카라과", "마나과");
        northAmerica.put("도미니카 공화국", "산토도밍고");
        northAmerica.put("도미니카 연방", "로조");
        northAmerica.put("멕시코", "멕시코 시티");
        northAmerica.put("미국", "워싱턴 D.C.");
        northAmerica.put("바베이도스", "브리지타운");
        northAmerica.put("바하마", "나소");
        northAmerica.put("벨리즈", "벨모판");
        northAmerica.put("세인트루시아", "캐스트리스");
        northAmerica.put("세인트빈센트 그레나딘", "킹스타운");
        northAmerica.put("세인트키츠 네비스", "바스테르");
        northAmerica.put("아이티", "포르토프랭스");
        northAmerica.put("앤티가 바부다", "세인트존스");
        northAmerica.put("엘살바도르", "산살바도르");
        northAmerica.put("온두라스", "테구시갈파");
        northAmerica.put("자메이카", "킹스턴");
        northAmerica.put("캐나다", "오타와");
        northAmerica.put("코스타리카", "산호세");
        northAmerica.put("쿠바", "아바나");
        northAmerica.put("크리니다드 토바고", "포트오브스페인");
        northAmerica.put("파나마", "파나마 시티");
        continentCapitals.put("북아메리카", northAmerica);

        //남아메리카
        Map<String, String> southAmerica = new HashMap<>();
        southAmerica.put("가이아나", "조지타운");
        southAmerica.put("베네수엘라", "카라카스");
        southAmerica.put("볼리비아", "라파스");
        southAmerica.put("브라질", "브라질리아");
        southAmerica.put("수리남", "파라마리보");
        southAmerica.put("아르헨티나", "부에노스아이레스");
        southAmerica.put("에콰도르", "키토");
        southAmerica.put("우루과이", "몬테비데오");
        southAmerica.put("칠레", "산티아고");
        southAmerica.put("콜롬비아", "보고타");
        southAmerica.put("파리과이", "아순시온");
        southAmerica.put("페루", "리마");
        continentCapitals.put("남아메리카", southAmerica);

        //오세아니아
        Map<String, String> oceania = new HashMap<>();
        oceania.put("나오루", "야렌");
        oceania.put("뉴질랜드", "웰링턴");
        oceania.put("마셜 제도", "마주로");
        oceania.put("미크로네시아 연방", "팔라키르");
        oceania.put("바누아투", "포트빌라");
        oceania.put("사모아", "아피아");
        oceania.put("솔로몬 제도", "호니아라");
        oceania.put("키라바시", "사우스타라와");
        oceania.put("통가", "누쿠알로파");
        oceania.put("투발루", "푸나푸티");
        oceania.put("파푸아뉴기니", "포트모르즈비");
        oceania.put("팔라우", "응게룰무드");
        oceania.put("피지", "수바");
        oceania.put("호주", "캔버라");
        continentCapitals.put("오세아니아", oceania);

        // ===== 게임 시작 =====
        System.out.println("🌍 나라 수도 맞추기 게임 🌍");
        System.out.println("대륙을 선택하세요");

        for (String continent : continentCapitals.keySet()) {
            System.out.println("- " + continent);
        }

        System.out.print("\n▶ 대륙 입력: ");
        String continentInput = scanner.nextLine().trim();

        if (!continentCapitals.containsKey(continentInput)) {
            System.out.println("❌ 존재하지 않는 대륙입니다.");
            return;
        }

        Map<String, String> selectedMap = continentCapitals.get(continentInput);
        List<String> countries = new ArrayList<>(selectedMap.keySet());

        int score = 0;
        int total = 0;

        while (true) {
            String country = countries.get(random.nextInt(countries.size()));
            String capital = selectedMap.get(country);

            System.out.println("\n❓ 문제: " + country + "의 수도는?");
            System.out.print("▶ 정답 입력 (종료: q): ");
            String answer = scanner.nextLine().trim();

            if (answer.equalsIgnoreCase("q")) {
                break;
            }

            total++;

            if (answer.equals(capital)) {
                score++;
                System.out.println("✅ 정답!");
            } else {
                System.out.println("❌ 틀림! 정답은 " + capital);
            }
        }
        System.out.println("\n🎮 게임 종료!");
        System.out.println("총 문제 수: " + total);
        System.out.println("맞힌 개수: " + score);
        System.out.println("정답률: " + (total == 0 ? 0 : (score * 100 / total)) + "%");

        scanner.close();
    }
}
