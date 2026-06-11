import java.util.*;

class Message {
    String recipient;
    String message;
    String flag;
    String hash;
    String id;

    public Message(String recipient, String message, String flag, String id) {
        this.recipient = recipient;
        this.message = message;
        this.flag = flag;
        this.id = id;
        this.hash = Integer.toString(message.hashCode());
    }
}

public class MessageSystem {
    static ArrayList<Message> sentMessages = new ArrayList<>();
    static ArrayList<Message> disregardedMessages = new ArrayList<>();
    static ArrayList<Message> storedMessages = new ArrayList<>();
    static ArrayList<String> messageHashes = new ArrayList<>();
    static ArrayList<String> messageIDs = new ArrayList<>();

    public static void main(String[] args) {
        // Populate test data
        populateTestData();

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Sent Messages");
            System.out.println("2. Disregarded Messages");
            System.out.println("3. Stored Messages");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: displaySentMessages(); break;
                case 2: displayDisregardedMessages(); break;
                case 3: storedMessagesMenu(sc); break;
                case 4: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 4);
    }

    // Populate arrays with test data
    static void populateTestData() {
        Message m1 = new Message("+27834557896", "Did you get the cake?", "Sent", "M1");
        Message m2 = new Message("+27838884567", "Where are you? You are late! I have asked you to be on time.", "Stored", "M2");
        Message m3 = new Message("+27834484567", "Yohoooo, I am at your gate.", "Disregard", "M3");
        Message m4 = new Message("0838884567", "It is dinner time !", "Sent", "M4");
        Message m5 = new Message("+27838884567", "Ok, I am leaving without you.", "Stored", "M5");

        addMessage(m1);
        addMessage(m2);
        addMessage(m3);
        addMessage(m4);
        addMessage(m5);
    }

    static void addMessage(Message m) {
        if (m.flag.equals("Sent")) sentMessages.add(m);
        else if (m.flag.equals("Disregard")) disregardedMessages.add(m);
        else if (m.flag.equals("Stored")) storedMessages.add(m);

        messageHashes.add(m.hash);
        messageIDs.add(m.id);
    }

    static void displaySentMessages() {
        System.out.println("\n--- Sent Messages ---");
        for (Message m : sentMessages) {
            System.out.println(m.message);
        }
    }

    static void displayDisregardedMessages() {
        System.out.println("\n--- Disregarded Messages ---");
        for (Message m : disregardedMessages) {
            System.out.println(m.message);
        }
    }

    static void storedMessagesMenu(Scanner sc) {
        int option;
        do {
            System.out.println("\n--- Stored Messages Menu ---");
            System.out.println("1. Display sender & recipient");
            System.out.println("2. Display longest message");
            System.out.println("3. Search by message ID");
            System.out.println("4. Search by recipient");
            System.out.println("5. Delete by hash");
            System.out.println("6. Display full report");
            System.out.println("7. Back");
            System.out.print("Enter option: ");
            option = sc.nextInt();

            switch (option) {
                case 1: displaySenderRecipient(); break;
                case 2: displayLongestMessage(); break;
                case 3: searchByID(sc); break;
                case 4: searchByRecipient(sc); break;
                case 5: deleteByHash(sc); break;
                case 6: displayReport(); break;
                case 7: break;
                default: System.out.println("Invalid option!");
            }
        } while (option != 7);
    }

    static void displaySenderRecipient() {
        for (Message m : storedMessages) {
            System.out.println("Recipient: " + m.recipient + " | Message: " + m.message);
        }
    }

    static void displayLongestMessage() {
        Message longest = null;
        for (Message m : storedMessages) {
            if (longest == null || m.message.length() > longest.message.length()) {
                longest = m;
            }
        }
        System.out.println("Longest Message: " + longest.message);
    }

    static void searchByID(Scanner sc) {
        System.out.print("Enter Message ID: ");
        String id = sc.next();
        for (Message m : storedMessages) {
            if (m.id.equals(id)) {
                System.out.println("Recipient: " + m.recipient + " | Message: " + m.message);
                return;
            }
        }
        System.out.println("Message ID not found.");
    }

    static void searchByRecipient(Scanner sc) {
        System.out.print("Enter Recipient: ");
        String rec = sc.next();
        for (Message m : storedMessages) {
            if (m.recipient.equals(rec)) {
                System.out.println("Message: " + m.message);
            }
        }
    }

    static void deleteByHash(Scanner sc) {
        System.out.print("Enter Message Hash: ");
        String hash = sc.next();
        Iterator<Message> it = storedMessages.iterator();
        while (it.hasNext()) {
            Message m = it.next();
            if (m.hash.equals(hash)) {
                it.remove();
                System.out.println("Message: \"" + m.message + "\" successfully deleted.");
                return;
            }
        }
        System.out.println("Message hash not found.");
    }

    static void displayReport() {
        System.out.println("\n--- Stored Messages Report ---");
        for (Message m : storedMessages) {
            System.out.println("ID: " + m.id + " | Recipient: " + m.recipient + " | Message: " + m.message + " | Hash: " + m.hash);
        }
    }
}
