import java.util.*;

/*
=============================================================
 QueueMate Smart Token Management System
=============================================================

DSA Concept Used:
Queue (FIFO – First Come First Serve)

Course Outcomes Covered:

CO1: Algorithm efficiency (Queue operations O(1))
CO2: Abstract Data Types using Queue (Java Collections)
CO3: Applying Queue to real-world workflow (Token system)
CO4: Use of Java Collections Framework
CO5: Practical application of Linear Data Structures
CO6: Development of real-world DSA application

=============================================================
*/

class Token {

    int tokenNumber;
    String customerName;
    String type; // Normal or Emergency

    // Constructor
    Token(int tokenNumber, String customerName, String type) {
        this.tokenNumber = tokenNumber;
        this.customerName = customerName;
        this.type = type;
    }

    // Display token details
    public String toString() {
        return "Token " + tokenNumber + " | Name: " + customerName + " | Type: " + type;
    }
}

public class QueueMateSystem {

    /*
    ----------------------------------------------------------
    CO2 & CO4
    Using Queue ADT with LinkedList from Java Collections
    ----------------------------------------------------------
    */

    static Queue<Token> normalQueue = new LinkedList<>();
    static Queue<Token> emergencyQueue = new LinkedList<>();

    static int tokenCounter = 1;

    static Scanner sc = new Scanner(System.in);

    /*
    ----------------------------------------------------------
    Function: Add Normal Token
    Operation: Enqueue
    CO3: Applying queue insertion in real-world workflow
    Time Complexity (CO1): O(1)
    ----------------------------------------------------------
    */

    public static void addNormalToken() {

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        Token token = new Token(tokenCounter++, name, "Normal");

        normalQueue.add(token);

        System.out.println("Normal Token Generated -> " + token);
    }

    /*
    ----------------------------------------------------------
    Function: Add Emergency Token
    CO3: Emergency customers given priority queue
    Time Complexity (CO1): O(1)
    ----------------------------------------------------------
    */

    public static void addEmergencyToken() {

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        Token token = new Token(tokenCounter++, name, "Emergency");

        emergencyQueue.add(token);

        System.out.println("Emergency Token Generated -> " + token);
    }

    /*
    ----------------------------------------------------------
    Function: Serve Next Token
    Operation: Dequeue
    CO3: FIFO service model
    Emergency tokens served first
    Time Complexity (CO1): O(1)
    ----------------------------------------------------------
    */

    public static void serveToken() {

        Token servedToken;

        if (!emergencyQueue.isEmpty()) {

            servedToken = emergencyQueue.poll(); // dequeue
            System.out.println("Serving Emergency Customer:");
            System.out.println(servedToken);

        }

        else if (!normalQueue.isEmpty()) {

            servedToken = normalQueue.poll(); // dequeue
            System.out.println("Serving Normal Customer:");
            System.out.println(servedToken);

        }

        else {

            System.out.println("No customers waiting.");

        }

    }

    /*
    ----------------------------------------------------------
    Function: Display Queue
    CO2: Traversal operation
    Time Complexity (CO1): O(n)
    ----------------------------------------------------------
    */

    public static void displayQueues() {

        System.out.println("\n========== CURRENT QUEUE ==========");

        System.out.println("\nEmergency Queue:");

        if (emergencyQueue.isEmpty()) {
            System.out.println("No emergency customers.");
        } else {
            for (Token t : emergencyQueue) {
                System.out.println(t);
            }
        }

        System.out.println("\nNormal Queue:");

        if (normalQueue.isEmpty()) {
            System.out.println("No normal customers.");
        } else {
            for (Token t : normalQueue) {
                System.out.println(t);
            }
        }

    }

    /*
    ----------------------------------------------------------
    Function: Queue Statistics
    CO5: Practical system monitoring
    ----------------------------------------------------------
    */

    public static void showStatistics() {

        int normalCount = normalQueue.size();
        int emergencyCount = emergencyQueue.size();
        int total = normalCount + emergencyCount;

        System.out.println("\n========== SYSTEM STATISTICS ==========");

        System.out.println("Normal Tokens Waiting: " + normalCount);
        System.out.println("Emergency Tokens Waiting: " + emergencyCount);
        System.out.println("Total Tokens Waiting: " + total);

    }

    /*
    ----------------------------------------------------------
    Main Method
    CO6: Development of full DSA application
    ----------------------------------------------------------
    */

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n=====================================");
            System.out.println("   QueueMate Smart Token System");
            System.out.println("=====================================");

            System.out.println("1. Generate Normal Token");
            System.out.println("2. Generate Emergency Token");
            System.out.println("3. Serve Next Token");
            System.out.println("4. Display Queue");
            System.out.println("5. Show Statistics");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addNormalToken();
                    break;

                case 2:
                    addEmergencyToken();
                    break;

                case 3:
                    serveToken();
                    break;

                case 4:
                    displayQueues();
                    break;

                case 5:
                    showStatistics();
                    break;

                case 6:
                    System.out.println("System Closed.");
                    break;

                default:
                    System.out.println("Invalid Choice.");

            }

        } while (choice != 6);

    }
}