public class User {
    protected String name;
    protected int id;

    User(String name, int id) {
        this.name = name;
        this.id = id;
    }

    void display() {
        System.out.println("Name: " + name + ", ID: " + id);
    }
}


class Customer extends User {
    String address;

    Customer(String name, int id, String address) {
        super(name, id);
        this.address = address;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Address: " + address);
    }
}


class PremiumCustomer extends Customer {
    double discount;

    PremiumCustomer(String name, int id, String address, double discount) {
        super(name, id, address);
        this.discount = discount;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Discount: " + discount);
    }
}


class Seller extends User {
    String category;

    Seller(String name, int id, String category) {
        super(name, id);
        this.category = category;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Category: " + category);
    }
}


final class Admin extends User {
    Admin(String name, int id) {
        super(name, id);
    }
}


class Rules {
    final void showRules() {
        System.out.println("Follow platform rules.");
    }
}


class Platform {
    static void info() {
        System.out.println("This is an online shopping platform.");
    }
}

class ECommercePlatform extends Platform {
    static void info() {
        System.out.println("This is an advanced e-commerce platform.");
    }
}
