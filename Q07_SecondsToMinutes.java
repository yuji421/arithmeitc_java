import java.util.Scanner;

/**
 * Q07_SecondsToMinutes
 * 秒数を分と秒に変換して表示する。
 */
public class Q07_SecondsToMinutes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("秒数を入力: ");
        int seconds = sc.nextInt();
        int minutes = seconds / 60;
        int remainingSeconds = seconds % 60;
        System.out.println(minutes + "分" + remainingSeconds + "秒");
        sc.close();
    }
}
