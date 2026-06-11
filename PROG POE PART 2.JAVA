//PROG POE PART 2
import java.util.Scanner;

public class QuickChat {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Login Section(USERNAME)
        System.out.println("Welcome to QuickChat");

        System.out.print("Enter username: ");
        String username = input.nextLine();

        //PASSWORD

        System.out.print("Enter password: ");
        string password = input.nextLine();

        // Simple login checkz
        if (username.equals("admin") && password.equals("1234")) {

            System.out.println("Login successful!\n");

            // Ask user how many messages they want to send
            System.out.print("How many messages would you like to send? ");
            int totalMessages = input.nextInt();
            input.nextLine();

            int messagesSent = 0;

            // Program runs until user chooses quit
            while (true) {

                System.out.println("\n===== QUICKCHAT MENU =====");
                System.out.println("1. Send Messages");
                System.out.println("2. Show recently sent messages");
                System.out.println("3. Quit");
                System.out.print("Choose an option: ");

                int choice = input.nextInt();
                input.nextLine();

                // OPTION 1 - SEND MESSAGE
                if (choice == 1) {

                    // Check if message limit reached
                    if (messagesSent >= totalMessages) {
                        System.out.println("You have reached your message limit.");
                        continue;
                    }

                    // Recipient number
                    System.out.print("Enter recipient number: ");
                    String recipient = input.nextLine();

                    // Validation
                    if (recipient.length() > 10 || !recipient.startsWith("+")) {
                        System.out.println("Cell phone number is incorrectly formatted.");
                        continue;
                    }

                    // Message
                    System.out.print("Enter your message: ");
                    String message = input.nextLine();

                    // Message validation
                    if (message.length() > 250) {
                        System.out.println("Please enter a message of less than 250 characters.");
                        continue;
                    } else {
                        System.out.println("Message sent.");
                    }

                    // Generate random 10-digit message ID
                    Random random = new Random();
                    long messageID = 1000000000L + (long)(random.nextDouble() * 9000000000L);

                    // Create message hash
                    String[] words = message.split(" ");
                    String firstWord = words[0].toUpperCase();
                    String lastWord = words[words.length - 1].toUpperCase();

                    String messageHash = "00:" + messagesSent + ":" + firstWord + lastWord;

                    // Ask user what to do with message
                    System.out.println("\nChoose an option:");
                    System.out.println("1. Send Message");
                    System.out.println("2. Disregard Message");
                    System.out.println("3. Store Message to send later");
                    System.out.print("Enter option: ");

                    int messageOption = input.nextInt();
                    input.nextLine();

                    if (messageOption == 1) {

                        messagesSent++;

                        System.out.println("\nMessage successfully sent");

                        // Display message details
                        System.out.println("--------------------------------");
                        System.out.println("Message ID: " + messageID);
                        System.out.println("Message Hash: " + messageHash);
                        System.out.println("Recipient: " + recipient);
                        System.out.println("Message: " + message);
                        System.out.println("--------------------------------");

                    } else if (messageOption == 2) {

                        System.out.println("Message deleted.");

                    } else if (messageOption == 3) {

                        System.out.println("Message successfully stored.");

                    } else {

                        System.out.println("Invalid option.");
                    }

                }

                // OPTION 2
                else if (choice == 2) {
                    System.out.println("Coming Soon.");
                }

                // OPTION 3
                else if (choice == 3) {
                    System.out.println("\nTotal messages sent: " + messagesSent);
                    System.out.println("Thank you for using QuickChat!");
                    break;
                }

                // INVALID OPTION
                else {
                    System.out.println("Invalid menu option.");
                }
            }

        } else {
            System.out.println("Invalid username or password.");
        }

        input.close();
    }
}
```


* Delete message option
* Store message option
* Total messages counter
* Quit option

# Example Login

```text
Username: admin
Password: 1234
```

# Example Recipient Number

```text
+27812345
```
