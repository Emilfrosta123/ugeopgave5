public class Lion extends Animal {

    public Lion(String name) {
        super(name, 80);
    }

    public int attack() {
        return 15;
    }

    public String toString() {
        return "Lion \"" + name + "\" (energy: " + energy + ")";
    }
}