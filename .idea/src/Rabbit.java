public class Rabbit extends Animal {

    public Rabbit(String name) {
        super(name, 120);
    }

    public int attack() {
        return 4;
    }

    public String toString() {
        return "Rabbit \"" + name + "\" (energy: " + energy + ")";
    }
}