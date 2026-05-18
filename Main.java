import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ItemDAO dao = new ItemDAO();

        while (true) {

            System.out.println("\n===== Campus Lost & Found Manager =====");

            System.out.println("1. Add Item");
            System.out.println("2. View Items");
            System.out.println("3. Search Item");
            System.out.println("4. Mark Item as Returned");
            System.out.println("5. Delete Item");
            System.out.println("6. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Item Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter Description: ");
                    String description = sc.nextLine();

                    System.out.print("Enter Status (Lost/Found): ");
                    String status = sc.nextLine();

                    System.out.print("Enter Contact: ");
                    String contact = sc.nextLine();

                    Item item = new Item(name, category, description, status, contact);

                    dao.addItem(item);

                    break;

                case 2:

                    dao.viewItems();

                    break;
                case 3:

                    System.out.print("Enter Item Name to Search: ");
                    String keyword = sc.nextLine();

                    dao.searchItem(keyword);

                    break;
                case 4:

                    System.out.print("Enter Item ID: ");
                    int returnId = sc.nextInt();

                    dao.markReturned(returnId);

                    break;

                case 5:

                    System.out.print("Enter Item ID to Delete: ");
                    int deleteId = sc.nextInt();

                    dao.deleteItem(deleteId);

                    break;

                case 6:

                    System.out.println("Exiting...");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
        
    }
}