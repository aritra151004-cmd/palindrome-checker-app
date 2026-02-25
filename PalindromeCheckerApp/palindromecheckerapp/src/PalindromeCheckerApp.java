/**
 * UC1: Application Entry & Welcome Message
 * ----------------------------------------
 * Goal: Display a welcome message and application details at startup.
 * Actor: User
 *
 * Key Concepts:
 * - Class: Container for the Palindrome Checker application logic.
 * - Main Method: Entry point of the Java application.
 * - Static Keyword: Allows JVM to invoke main() without object creation.
 * - Console Output: Uses System.out.println() to display messages.
 * - Application Flow Control: Defines startup behavior.
 *
 * @author Developer
 * @version 1.0
 */
public class PalindromeCheckerApp {

    /**
     * Application entry point.
     * JVM invokes this method when the program starts.
     *
     * @param args Command-line arguments
     */
    public static void main(String[] args) {

        // Display welcome message
        System.out.println("==========================================");
        System.out.println("   PALINDROME CHECKER MANAGEMENT SYSTEM   ");
        System.out.println("==========================================");

        // Display application details
        System.out.println("Version: 1.0");
        System.out.println("Status : Application Started Successfully");

        // Flow continues to next use case (not implemented yet)
        System.out.println("Ready for next operation...");
    }
}
