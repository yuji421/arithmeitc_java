import java.util.Scanner;

/**
 * Q03_Multiplication
 * ユーザーが入力した数を2倍して表示する。
 */
public class Q03_Multiplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("数値を入力: ");
        int num = sc.nextInt();
        System.out.println("2倍: " + (num * 2));
        sc.close();
    }
}
