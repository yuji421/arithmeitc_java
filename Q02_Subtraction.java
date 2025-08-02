import java.util.Scanner;

/**
 * Q02_Subtraction
 * 2つの整数を引き算して結果を表示する。
 */
public class Q02_Subtraction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("引かれる数を入力: ");
        int a = sc.nextInt();
        System.out.print("引く数を入力: ");
        int b = sc.nextInt();
        System.out.println("差: " + (a - b));
        sc.close();
    }
}
