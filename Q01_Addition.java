import java.util.Scanner;

/**
 * Q01_Addition
 * ユーザーが入力した2つの整数を加算して表示する。
 */
public class Q01_Addition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("1つ目の整数を入力: ");
        int a = sc.nextInt();
        System.out.print("2つ目の整数を入力: ");
        int b = sc.nextInt();
        System.out.println("合計: " + (a + b));
        sc.close();
    }
}
