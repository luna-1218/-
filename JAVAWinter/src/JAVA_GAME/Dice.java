// 2026.01.07
package JAVA_GAME;
import java.util.Random;
import java.util.Scanner;

public class Dice {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("사용자의 닉네임 : ");
        String nickname = scanner.nextLine();

        int score = 0;
        int life = 10;
        boolean isRunning = true;

        while (isRunning){
            System.out.println();
            System.out.println("현재 score : "+score);
            System.out.println("현재 life : "+life);
            System.out.println("==============================");


            int userDice = random.nextInt(6)+1;
            int computerDice = random.nextInt(6)+1;
            System.out.println(nickname+"님의 주사위 번호 : "+userDice);
            System.out.println("AI의 주사위 번호 : "+computerDice);
            System.out.println();

            if(userDice>computerDice){
                System.out.println(nickname+"님이 승리하셨습니다!🎉");
                score +=10;
            }else if (userDice<computerDice){
                System.out.println(nickname+"님이 패배하셨습니다...😞");
                life -=1;
            }else {
                System.out.println("비겼습니다.😟");
            }
            if(score>=50){
                System.out.println();
                System.out.println("게임에서 승리하였습니다!!축하합니다~!🎉🥳");
                break;
            }
            if (life <=0){
                System.out.println();
                System.out.println("life가 0이 되어 게임에서 패배하였습니다...😢");
                break;
            }
            System.out.println("\n게임을 계속하시겠습니까?(예: y,아니요: n)");
            String answer = scanner.next();

            if (!answer.equalsIgnoreCase("y")){
                System.out.println("게임을 종료합니다.");
                isRunning = false;
            }
        }
        scanner.close();
    }
}
