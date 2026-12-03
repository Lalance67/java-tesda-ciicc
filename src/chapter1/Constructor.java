package chapter1;

public class Constructor {

    String first;
    String last;
    String full;

    public Constructor() {
        this.first = "Lance";
        this.last = "De Belen";
        this.full = this.first + " " +  this.last;
    }

    public static void main(String[] args) {
        Constructor name = new Constructor();
        name.first = "Juan";
        name.last = "Dela Cruz";
        System.out.println(name.full);
    }
}