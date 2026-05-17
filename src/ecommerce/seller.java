package ecommerce;
class Seller extends User {

    private String category;

    Seller(String name, int id, String category) {
        super(name, id);
        this.category = category;
    }

    @Override
    void display() {
        System.out.println(getName() + " " + getId());
        System.out.println(category);
    }
}

