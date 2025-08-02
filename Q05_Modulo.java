import java.util.Scanner;

/**
 * Q05_Modulo
 * ユーザーが入力した2つの整数の余りを計算して表示する。
 */
public class Q05_Modulo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("割られる数を入力: ");
        int a = sc.nextInt();
        System.out.print("割る数を入力: ");
        int b = sc.nextInt();
        System.out.println("余り: " + (a % b));
        sc.close();
    }
}

