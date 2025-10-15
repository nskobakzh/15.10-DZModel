import java.util.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.println("Enter first number");
        int firstNumber = in.nextInt();
        System.out.println("Enter second number");
        int secondNumber = in.nextInt();

        if (firstNumber - secondNumber >= 100) System.out.println("YES");
        else System.out.println("NO");

    }
}
