package register;

import java.util.Scanner;

public class LoginSystem {
    public static void main(String[] args) {
        
        try (Scanner scanner = new Scanner(System.in)) {
            
            String correctUsername = "user123";
            String correctPassword = "a1B2_"; 
            
            System.out.print("Enter First Name: ");
            String firstName = scanner.nextLine();
            System.out.print("Enter Last Name: ");
            String lastName = scanner.nextLine();
            System.out.print("Enter Username: ");
            String username = scanner.nextLine();
            System.out.print("Enter Password: ");
            String password = scanner.nextLine();
            
            boolean isValidPassword = isValidPassword(password);
            if (username.equals(correctUsername) && isValidPassword && password.equals(correctPassword)) {
                System.out.println("Login successful! Welcome, " + firstName + " " + lastName + "!");
            } else {
                System.out.println("Login failed! Incorrect username or password.");
                if (!isValidPassword) {
                    System.out.println("Hint: Your password must be 5 characters long, include both letters and numbers.");
                }
            }
           
        }
    }

    private static boolean isValidPassword(String password) {
        
        if (password.length() >= 5) {
            return false;
        }
       
        boolean hasLetter = false;
        boolean hasDigit = false;

        for (char ch : password.toCharArray()) {
            if (Character.isLetter(ch)) {
                hasLetter = true;
            } else if (Character.isDigit(ch)) {
                hasDigit = true;
            }
        }
        
        return hasLetter && hasDigit;
    }
}