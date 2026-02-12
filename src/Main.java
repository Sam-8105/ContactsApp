import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ContactManager manager = new ContactManager();
        boolean running = true;

        System.out.println("Welcome to Contact Manager");

        while(running){
            System.out.println("\n---Menu---");
            System.out.println("1. Add Contact");
            System.out.println("2. View all Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Exit");
            System.out.println("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1:
                    System.out.println("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.println("Enter Phone Number: ");
                    String number = sc.nextLine();
                    System.out.println("Enter Email: ");
                    String email = sc.nextLine();
                    manager.addContact(name, number, email);
                    break;
                case 2:
                    manager.viewAllContacts();
                    break;
                case 3:
                    System.out.println("Enter name to search: ");
                    String searchName = sc.nextLine();
                    manager.searchContact(searchName);
                    break;
                case 4:
                    System.out.println("Exiting.... byeeeee...");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid Choice: try again.");
            }
        }
        sc.close();
    }
}