import java.util.Scanner;

public class M6 {

    static double calculateBill(int units) {
        return units * 5;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int units = sc.nextInt();

        System.out.println("Bill = " + calculateBill(units));
    }
}