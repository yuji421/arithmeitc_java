import java.util.Scanner;

/**
 * Q10_ArithmeticChallenge
 * 3つの整数を使って (a + b) % c の計算結果を表示する。
 */
public class Q10_ArithmeticChallenge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("aを入力: ");
        int a = sc.nextInt();
        System.out.print("bを入力: ");
        int b = sc.nextInt();
        System.out.print("cを入力: ");
        int c = sc.nextInt();
        int result = (a + b) % c;
        System.out.println("(a + b) % c の結果: " + result);
        sc.close();
    }
}
