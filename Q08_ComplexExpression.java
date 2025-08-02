import java.util.Scanner;

/**
 * Q08_ComplexExpression
 * 演算子の優先順位を確認するため、複雑な式の計算を行う。
 */
public class Q08_ComplexExpression {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("aを入力: ");
        int a = sc.nextInt();
        System.out.print("bを入力: ");
        int b = sc.nextInt();
        System.out.print("cを入力: ");
        int c = sc.nextInt();
        int result = a + b * c - b / 2;
        System.out.println("結果: " + result);
        sc.close();
    }
}
