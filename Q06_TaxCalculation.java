import java.util.Scanner;
/**
 * Q06_TaxCalculation
 * ユーザーが入力した金額に10%の消費税を加えた税込金額を表示（小数切り捨て）。
 */
public class Q06_TaxCalculation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("金額を入力: ");
        int price = sc.nextInt();
        //double型に変換されるのでキャスト
        int taxIncluded = (int)(price * 1.1);
        System.out.println("税込金額: " + taxIncluded + "円");
        sc.close();
    }
}
