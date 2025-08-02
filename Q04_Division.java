import java.util.Scanner;

/**
 * Q04_Division
 * 2つの整数を割り算し、結果を表示する（小数点以下切り捨て）。
 */
public class Q04_Division {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("割られる数を入力: ");
        int a = sc.nextInt();
        System.out.print("割る数を入力: ");
        int b = sc.nextInt();
        System.out.println("結果: " + (a / b));
        sc.close();
    }
}
