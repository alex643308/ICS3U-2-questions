import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        String username = getInput("Enter username: ");
        String password = getInput("Enter password: ");

        if (isValidPassword(password)) {
            System.out.println("Account created successfully!");
        } else {
            System.out.println("Password does not meet the requirements:");
            System.out.println("- At least 8 characters");
            System.out.println("- Must contain at least 1 digit");
            System.out.println("- Must not contain spaces");
        }
    }
    public static String getInput(String message) {
        Scanner input = new Scanner(System.in);
        System.out.print(message);
        return input.nextLine();
    }
    public static boolean isValidPassword(String password) {
        return password.length() >= 8 &&
                containsDigit(password) &&
                !password.contains(" ");
    }
    public static boolean containsDigit(String text) {
        for (char c : text.toCharArray()) {
            if (Character.isDigit(c)) {
                return true;
            }
        }
        return false;
    }
}