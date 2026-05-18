package rvt;
// Connecticut Chapter 100

public class UserFriendlyDivision {

    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        while (true) {
            int numerator;
            int divisor;

            System.out.println("Enter the numerator: ");
            String input = scanner.nextLine();
            if (input.length() > 0 && (input.charAt(0) == 'q' || input.charAt(0) == 'Q')) {
                break;
            }
            try {
                numerator = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("You entered bad data.");
                System.out.println("Please try again.");
                continue;
            }

            System.out.println("Enter the divisor: ");
            input = scanner.nextLine();
            if (input.length() > 0 && (input.charAt(0) == 'q' || input.charAt(0) == 'Q')) {
                break;
            }
            try {
                divisor = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("You entered bad data.");
                System.out.println("Please try again.");
                continue;
            }

            try {
                int result = numerator / divisor;
                System.out.println(numerator + " / " + divisor + " is " + result);
            } catch (ArithmeticException e) {
                System.out.println("You can't divide " + numerator + " by " + divisor);
            }
        }

        scanner.close();
    }
}