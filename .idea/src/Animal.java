public class Animal {
    String name;
    int energy;

    public Animal(String name, int energy) {
        this.name = name;
        this.energy = energy;
    }

    public String getName() {
        return name;
    }

    public int getEnergy() {
        return energy;
    }

    public void setEnergy(int energy) {
        this.energy = energy;
    }

    public boolean isActive() {
        return energy > 0;
    }

    public int attack() {
        return 5;
    }

    public String toString() {
        return name + " (energy: " + energy + ")";
    }
}