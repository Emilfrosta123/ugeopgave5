import java.util.Random;

public class Wolf extends Animal {

    public Wolf(String name) {
        super(name, 70);
    }

    public int attack() {
        Random random = new Random();
        return random.nextInt(20) + 1;
    }

    public String toString() {
        return "Wolf \"" + name + "\" (energy: " + energy + ")";
    }
}