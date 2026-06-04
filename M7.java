import java.util.Scanner;

public class M7 {

    static boolean checkLength(String pass) {
        return pass.length() >= 8;
    }

    static boolean hasDigit(String pass) {
        for(char c : pass.toCharArray()) {
            if(Character.isDigit(c))
                return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String pass = sc.nextLine();

        if(checkLength(pass) && hasDigit(pass))
            System.out.println("Valid Password");
        else
            System.out.println("Invalid Password");
    }
}