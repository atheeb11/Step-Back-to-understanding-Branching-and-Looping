import java.util.Scanner;

public class PasswordSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String correctPassword = "admin";
        int attempts = 0;
        boolean loggedIn = false;

        // Logic: Use while loop for attempts
        while (attempts < 3) {
            System.out.print("Enter password: ");
            String userGuess = input.next();

            if (userGuess.equals(correctPassword)) {
                System.out.println("Login Successful!");
                loggedIn = true;
                break; // Stop the loop early
            } else {
                attempts++;
                System.out.println("Incorrect. Attempts left: " + (3 - attempts));
            }
        }

        if (!loggedIn) {
            System.out.println("Account Locked!");
        }
    }
}