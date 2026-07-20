import java.util.Scanner;

class Book {

    String bookId;
    String title;
    String author;
    boolean isIssued;

    void assignData(String bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    void issueBook() {

        if (isIssued) {
            System.out.println("Book is already issued.");
        } else {
            isIssued = true;
            System.out.println("Book issued successfully.");
        }
    }

    void returnBook() {

        if (!isIssued) {
            System.out.println("Book is already available.");
        } else {
            isIssued = false;
            System.out.println("Book returned successfully.");
        }
    }

    void displayBook() {

        System.out.println("\nBOOK DETAILS");
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);

        if (isIssued) {
            System.out.println("Book Status: Issued");
        } else {
            System.out.println("Book Status: Available");
        }
    }
}

public class LibraryManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Book book1 = new Book();
        Book book2 = new Book();

        System.out.println("Enter Details of Book 1");

        System.out.print("Book ID: ");
        String id = sc.nextLine().trim();

        System.out.print("Title: ");
        String title = sc.nextLine().trim();

        System.out.print("Author: ");
        String author = sc.nextLine().trim();

        if (id.isEmpty() || title.isEmpty() || author.isEmpty()) {
            System.out.println("Invalid input!");
            sc.close();
            return;
        }

        book1.assignData(id, title, author);

        book2.assignData("B102", "Java Complete Reference", "Herbert Schildt");

        System.out.println("\nChoose Operation");
        System.out.println("1. Issue Book");
        System.out.println("2. Return Book");

        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                book1.issueBook();
                book1.displayBook();

                System.out.println("\nTrying to issue the same book again...");
                book1.issueBook();
                break;

            case 2:
                book1.returnBook();
                book1.displayBook();

                System.out.println("\nTrying to return the same book again...");
                book1.returnBook();
                break;

            default:
                System.out.println("Invalid choice!");
        }

        System.out.println("\nSecond Book Details");
        book2.displayBook();

        sc.close();
    }
}