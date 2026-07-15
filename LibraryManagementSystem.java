import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

// Book Class
class Book {
    int id;
    String title;
    String author;
    boolean isAvailable;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isAvailable = true; 
    }
}


public class LibraryManagementSystem {

    
    private static ArrayList<Book> bookList = new ArrayList<>(); //  book storing  Array
    private static Queue<String> waitingQueue = new LinkedList<>(); //  waiting lists Queue 
    private static Stack<String> transactionHistory = new Stack<>(); //  history logs Stack 

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        
        bookList.add(new Book(101, "Madol Doowa", "Martin Wickramasingha"));
        bookList.add(new Book(102, "Hath Pana", "Kumarathunga Munidasa"));
        bookList.add(new Book(103, "Gamperaliya", "Martin Wickramasingha"));
        bookList.add(new Book(104, "Amba Yaluwo", "T.B.Ilangarathna"));
        bookList.add(new Book(105, "Golu Hadawatha", "Karunasena Jayalath"));
        bookList.add(new Book(106, "Thunman Handiya", "Mahagama Sekara"));
        bookList.add(new Book(107, "Ape Gama", "Martin Wickramasingha"));
        bookList.add(new Book(108, "Vilambeetha", "T.B.Ilangarathna"));

        while (true) {
            System.out.println("\n-------- LIBRARY MANAGEMENT SYSTEM -------");
            System.out.println("1. Display All Books");
            System.out.println("2. Issue a Book");
            System.out.println("3. Return a Book");
            System.out.println("4. View Waiting Queue");
            System.out.println("5. View Transaction History");
            System.out.println("6. Exit");
            System.out.print("Enter System Number (1-6): ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    displayBooks();
                    break;
                case 2:
                    System.out.print("Enter Book ID to issue: ");
                    int issueId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter Student Name: ");
                    String studentName = scanner.nextLine();
                    issueBook(issueId, studentName);
                    break;
                case 3:
                    System.out.print("Enter Book ID to return: ");
                    int returnId = scanner.nextInt();
                    returnBook(returnId);
                    break;
                case 4:
                    displayQueue();
                    break;
                case 5:
                    displayHistory();
                    break;
                case 6:
                    System.out.println(" Thank you!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice ! , check the Number.");
            }
        }
    }

    //display books
    private static void displayBooks() {
        System.out.println("\n---------------------- Book Inventory -------------------------");
        for (Book book : bookList) {
            String status = book.isAvailable ? "Available" : "Borrowed";
            System.out.println("ID: " + book.id + " | Title: " + book.title + " | Author: " + book.author + " | Status: " + status);
        }
    }

    // issue a book or place the student in a queue if unavailable
    private static void issueBook(int id, String studentName) {
        for (Book book : bookList) {
            if (book.id == id) {
                if (book.isAvailable) {
                    book.isAvailable = false;
                    System.out.println("Success: '" + book.title + "' has been issued to " + studentName + ".");
                    transactionHistory.push(studentName + " borrowed '" + book.title + "'"); 
                    return;
                } else {
                    System.out.println("Notice: This book is currently unavailable.");
                    waitingQueue.add(studentName); 
                    System.out.println("Success: " + studentName + " added to the Waiting Queue.");
                    return;
                }
            }
        }
        System.out.println("Error: Book ID not found!");
    }

    // book returns and the waiting queue
    private static void returnBook(int id) {
        for (Book book : bookList) {
            if (book.id == id) {
                if (!book.isAvailable) {
                    book.isAvailable = true;
                    System.out.println("Success: '" + book.title + "' has been successfully returned.");
                    transactionHistory.push("'" + book.title + "' was returned"); 

                    // Check if there is a pending student in the queue
                    if (!waitingQueue.isEmpty()) {
                        String nextStudent = waitingQueue.poll(); 
                        book.isAvailable = false;
                        System.out.println("Queue Alert: '" + book.title + "' automatically issued to next queued student: " + nextStudent);
                        transactionHistory.push(nextStudent + " borrowed '" + book.title + "' via Waiting Queue");
                    }
                    return;
                } else {
                    System.out.println("Validation Error: This book is already present in the library library inventory.");
                    return;
                }
            }
        }
        System.out.println("Error: Invalid Book ID!");
    }

    //  print the waiting line queue
    private static void displayQueue() {
        System.out.println("\n--- Waiting Queue ---");
        if (waitingQueue.isEmpty()) {
            System.out.println("The waiting queue is currently empty.");
        } else {
            System.out.println(waitingQueue);
        }
    }

    //  show the track records
    private static void displayHistory() {
        System.out.println("\n--- Recent Transaction History ---");
        if (transactionHistory.isEmpty()) {
            System.out.println("No transaction logs found.");
        } else {
            for (int i = transactionHistory.size() - 1; i >= 0; i--) {
                System.out.println(transactionHistory.get(i));
            }
        }
    }
}