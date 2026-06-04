import java.util.Scanner;

public class M1 {

    static int total(int[] m) {
        int sum = 0;
        for (int x : m) sum += x;
        return sum;
    }

    static double average(int total) {
        return total / 5.0;
    }

    static String result(int[] m) {
        for (int x : m) {
            if (x < 35) return "Fail";
        }
        return "Pass";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] marks = new int[5];
        for(int i=0;i<5;i++)
            marks[i] = sc.nextInt();

        int t = total(marks);

        System.out.println("Total = " + t);
        System.out.println("Average = " + average(t));
        System.out.println("Result = " + result(marks));
    }
}