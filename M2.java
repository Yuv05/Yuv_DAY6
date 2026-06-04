import java.util.Scanner;

public class M2{

    static boolean validate(int balance, int amount) {
        return amount <= balance;
    }

    static int updateBalance(int balance, int amount) {
        return balance - amount;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int balance = sc.nextInt();
        int amount = sc.nextInt();

        if(validate(balance, amount))
            System.out.println("Balance = " + updateBalance(balance, amount));
        else
            System.out.println("Insufficient Balance");
    }
}