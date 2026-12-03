package chapter1;
public class Toy {
    public String name;
    String brand;
    double price;
    int quantity;

    void setPrice(double price) {
        this.price = price;
    }

    public static void main(String args[]) {
    
        Toy toy1 = new Toy();
        toy1.name = "Rage pink";
        toy1.brand = "Lab vuvu";
        toy1.price = 5000;
        toy1.quantity = 12;

        System.out.println(toy1.name);
    }
}