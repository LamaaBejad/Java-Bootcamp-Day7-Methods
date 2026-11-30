import java.util.Scanner;

public class MethodsExercise {

    static Scanner input = new Scanner(System.in);

    // ===================== Exercise 1 =====================
    // Find the smallest number among three numbers
    public static double smallest(double a, double b, double c) {
        double min = a;
        if (b < min) min = b;
        if (c < min) min = c;
        return min;
    }

    public static void exercise1() {
        System.out.print("Input the first number: ");
        double x = input.nextDouble();
        System.out.print("Input the Second number: ");
        double y = input.nextDouble();
        System.out.print("Input the third number: ");
        double z = input.nextDouble();

        System.out.println("The smallest value is " + smallest(x, y, z));
    }

    // ===================== Exercise 2 =====================
    // Check if the number is negative, positive or zero
    public static String checkSign(int n) {
        if (n > 0) return "Positive";
        else if (n < 0) return "Negative";
        else return "Zero";
    }

    public static void exercise2() {
        System.out.print("Input a number: ");
        int n = input.nextInt();

        System.out.println("The number is " + checkSign(n));
    }

    // ===================== Exercise 3 =====================
    // Check whether a string is a valid password
    // The exercise text says 10, but the example (abcd1234) has only 8, so we use 8
    public static final int MIN_LENGTH = 8;

    public static boolean isValidPassword(String password) {
        if (password.length() < MIN_LENGTH) return false;

        int digitCount = 0;
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (Character.isDigit(ch)) {
                digitCount++;
            } else if (!Character.isLetter(ch)) {
                return false;
            }
        }
        return digitCount >= 2;
    }

    public static void exercise3() {
        System.out.println("1. A password must have at least eight characters.");
        System.out.println("2. A password consists of only letters and digits.");
        System.out.println("3. A password must contain at least two digits");
        System.out.print("Input a password (You are agreeing to the above Terms and Conditions.): ");
        String password = input.next();

        if (isValidPassword(password)) {
            System.out.println("Password is valid: " + password);
        } else {
            System.out.println("Not a valid password: " + password);
        }
    }

    public static void main(String[] args) {
        System.out.println("----- Exercise 1 -----");
        exercise1();

        System.out.println("\n----- Exercise 2 -----");
        exercise2();

        System.out.println("\n----- Exercise 3 -----");
        exercise3();

    }
}