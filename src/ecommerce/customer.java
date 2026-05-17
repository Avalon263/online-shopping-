package ecommerce;
class Customer extends User {

    private String address;

    Customer(String name, int id, String address) {
        super(name, id);
        this.address = address;
    }

    @Override
    void display() {
        System.out.println(getName() + " " + getId());
        System.out.println(address);
    }
}