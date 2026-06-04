import java.util.Scanner;

public class M3 {

    static double discount(double amount) {
        return amount * 0.10;
    }

    static double finalBill(double amount, double dis) {
        return amount - dis;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double amount = sc.nextDouble();

        double dis = discount(amount);

        System.out.println("Discount = " + dis);
        System.out.println("Final Bill = " + finalBill(amount, dis));
    }
}