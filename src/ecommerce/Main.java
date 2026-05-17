package ecommerce;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<User> users = new ArrayList<>();

        try {

            System.out.print("Enter name: ");
            String name = sc.nextLine();

            System.out.print("Enter id: ");
            int id = Integer.parseInt(sc.nextLine());

            Customer c = new Customer(name, id, "Addis Ababa");
            Seller s = new Seller("Wubrest", 2, "Electronics");

            users.add(c);
            users.add(s);

            for(User u : users) {
                u.display();
                System.out.println();
            }

        } catch(Exception e) {
            System.out.println("Invalid input");
        }

        sc.close();
    }
}

