public class Main {
    public static void main(String[] args) {

        Customer c = new Customer("Danayit", 1, "Addis Ababa");
        c.display();

        System.out.println();

        PremiumCustomer pc = new PremiumCustomer("Sara", 2, "Dubai", 0.2);
        pc.display();

        System.out.println();

        Seller s = new Seller("Wubrest", 3, "Electronics");
        s.display();

        System.out.println();

        Platform.info();
        ECommercePlatform.info();
    }
}

