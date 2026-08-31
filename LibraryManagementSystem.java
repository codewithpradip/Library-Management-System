import java.util.*;

public class LibraryManagementSystem {
    static ArrayList<String> books = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Remove Book");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter book name: ");
                    books.add(sc.nextLine());
                    System.out.println("Book added successfully.");
                    break;
                case 2:
                    if (books.isEmpty()) System.out.println("No books available.");
                    else {
                        System.out.println("Books:");
                        for (int i = 0; i < books.size(); i++)
                            System.out.println((i + 1) + ". " + books.get(i));
                    }
                    break;
                case 3:
                    System.out.print("Enter book name to search: ");
                    String search = sc.nextLine();
                    if (books.contains(search)) System.out.println("Book found.");
                    else System.out.println("Book not found.");
                    break;
                case 4:
                    System.out.print("Enter book name to remove: ");
                    String remove = sc.nextLine();
                    if (books.remove(remove)) System.out.println("Book removed.");
                    else System.out.println("Book not found.");
                    break;
                case 5:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 5);
        sc.close();
    }
}
