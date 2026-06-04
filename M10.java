import java.util.Scanner;

public class M10 {

    static int fineAmount(int days) {
        return days * 5;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int lateDays = sc.nextInt();

        System.out.println("Fine = " + fineAmount(lateDays));
    }
}