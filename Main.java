import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = new Library();

        int choice;

        do {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. View Issued Books");
            System.out.println("7. Remove Book");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Please enter a valid number: ");
                sc.nextLine();
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter book title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter author name: ");
                    String author = sc.nextLine();

                    if (title.trim().isEmpty() || author.trim().isEmpty()) {
                        System.out.println("Title and author cannot be empty.");
                    } else {
                        library.addBook(title.trim(), author.trim());
                    }

                    break;

                case 2:

                    library.viewBooks();
                    break;

                case 3:

                    System.out.print("Enter at least a complete word of author or book title to search: ");
                    String keyword = sc.nextLine();

                    library.searchBook(keyword.trim());
                    break;

                case 4:

                    System.out.print("Enter Book ID to issue: ");

                    if (sc.hasNextInt()) {
                        int issueId = sc.nextInt();
                        sc.nextLine();
                        library.issueBook(issueId);
                    } else {
                        System.out.println("Invalid Book ID.");
                        sc.nextLine();
                    }

                    break;

                case 5:

                    System.out.print("Enter Book ID to return: ");

                    if (sc.hasNextInt()) {
                        int returnId = sc.nextInt();
                        sc.nextLine();
                        library.returnBook(returnId);
                    } else {
                        System.out.println("Invalid Book ID.");
                        sc.nextLine();
                    }

                    break;

                case 6:

                    library.viewIssuedBooks();
                    break;

                case 7:

                    System.out.print("Enter Book ID to remove: ");

                    if (sc.hasNextInt()) {
                        int removeId = sc.nextInt();
                        sc.nextLine();
                        library.removeBook(removeId);
                    } else {
                        System.out.println("Invalid Book ID.");
                        sc.nextLine();
                    }

                    break;

                case 8:

                    System.out.println("Thank you for using the Library Management System!");
                    break;

                default:

                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 8);

        sc.close();
    }
}
