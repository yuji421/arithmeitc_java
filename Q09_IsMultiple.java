import java.util.Scanner;

/**
 * Q09_IsMultiple
 * ユーザーが入力した整数が3の倍数かつ5の倍数かどうかを判定する。
 */
public class Q09_IsMultiple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("整数を入力: ");
        int n = sc.nextInt();
        boolean isMultiple = (n % 3 == 0) && (n % 5 == 0);
        System.out.println("3の倍数かつ5の倍数ですか？: " + isMultiple);
        sc.close();
    }
}
