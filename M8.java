import java.util.Scanner;

public class M8 {

    static int totalRuns(int runs) {
        return runs;
    }

    static double strikeRate(int runs, int balls) {
        return (runs * 100.0) / balls;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int runs = sc.nextInt();
        int balls = sc.nextInt();

        System.out.println("Runs = " + totalRuns(runs));
        System.out.println("Strike Rate = " + strikeRate(runs, balls));
    }
}