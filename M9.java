import java.util.Scanner;

public class M9 {

    static double deliveryCharge(double amount) {
        return 50;
    }

    static double finalAmount(double amount) {
        return amount + deliveryCharge(amount);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double amount = sc.nextDouble();

        System.out.println("Delivery Charge = " + deliveryCharge(amount));
        System.out.println("Final Amount = " + finalAmount(amount));
    }
}