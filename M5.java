	import java.util.Scanner;

public class M5 {

    static int totalCost(int adult, int child) {
        return adult * 200 + child * 100;
    }

    static double discount(int total) {
        if(total > 1000)
            return total * 0.10;
        return 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int adult = sc.nextInt();
        int child = sc.nextInt();

        int total = totalCost(adult, child);
        double dis = discount(total);

        System.out.println("Total = " + total);
        System.out.println("Discount = " + dis);
        System.out.println("Pay = " + (total - dis));
    }
}