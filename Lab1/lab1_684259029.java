import java.util.Scanner;

public class lab1_684259029 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("กรุณาใส่ชื่อของคุณ : ");
        String name = sc.nextLine();

        System.out.print("กรุณาใส่คะแนนเก็บของคุณ : ");
        int myscore = sc.nextInt();

        System.out.print("กรุณาใส่คะแนนกลางภาคของคุณ : ");
        int midscore = sc.nextInt();

        System.out.print("กรุณาใส่คะแนนปลายภาคของคุณ : ");
        int finalscore = sc.nextInt();

        int allscore = myscore + midscore + finalscore;
        System.out.println("คะแนนของคุณทั้งหมดมี : " + allscore);

        if (allscore >= 80) {
            System.out.println("เกรด : A");
        }

        else if (allscore >= 70) {
            System.out.println("เกรด : B");
        } else if (allscore >= 60) {
            System.out.println("เกรด : C");
        } else if (allscore >= 50) {
            System.out.println("เกรด : D");
        } else if (allscore < 50) {
            System.out.println("เกรด : F");
        }
    }
}