public class Contest {
    Animal animal1;
    Animal animal2;
    int rounds;

    public Contest(Animal animal1, Animal animal2) {
        this.animal1 = animal1;
        this.animal2 = animal2;
        this.rounds = 0;
    }

    public void playRound() {
        rounds++;
        System.out.println("--- Round " + rounds + " ---");

        int damage1 = animal1.attack();
        animal2.setEnergy(animal2.getEnergy() - damage1);
        if (animal2.getEnergy() < 0) {
            animal2.setEnergy(0);
        }
        System.out.println(animal1.getName() + " attacks " + animal2.getName() + " for " + damage1 + "! (" + animal2.getName() + " has " + animal2.getEnergy() + " energy left)");

        if (animal2.isActive()) {
            int damage2 = animal2.attack();
            animal1.setEnergy(animal1.getEnergy() - damage2);
            if (animal1.getEnergy() < 0) {
                animal1.setEnergy(0);
            }
            System.out.println(animal2.getName() + " attacks " + animal1.getName() + " for " + damage2 + "! (" + animal1.getName() + " has " + animal1.getEnergy() + " energy left)");
        }

        System.out.println();
    }

    public Animal getWinner() {
        if (!animal1.isActive()) {
            return animal2;
        }
        if (!animal2.isActive()) {
            return animal1;
        }
        return null;
    }
}