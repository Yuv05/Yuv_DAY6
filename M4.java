import java.util.Scanner;

public class M4 {

    static double hra(double basic) {
        return basic * 0.20;
    }

    static double da(double basic) {
        return basic * 0.10;
    }

    static double gross(double basic) {
        return basic + hra(basic) + da(basic);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double basic = sc.nextDouble();

        System.out.println("HRA = " + hra(basic));
        System.out.println("DA = " + da(basic));
        System.out.println("Gross = " + gross(basic));
    }
}