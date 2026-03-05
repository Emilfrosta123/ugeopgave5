import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Building building = new Building("Office Building");

        Room meetingRoom = new Room("Meeting Room");
        meetingRoom.addLamp(new Lamp(60));
        meetingRoom.addLamp(new Lamp(60));
        meetingRoom.addLamp(new Lamp(100));
        meetingRoom.addWindow(new Window(120, 90));
        meetingRoom.addWindow(new Window(120, 90));

        Room kitchen = new Room("Kitchen");
        kitchen.addLamp(new Lamp(40));
        kitchen.addLamp(new Lamp(40));
        kitchen.addWindow(new Window(60, 60));

        Room office = new Room("Office");
        office.addLamp(new Lamp(75));
        office.addLamp(new Lamp(75));
        office.addLamp(new Lamp(60));
        office.addWindow(new Window(100, 80));

        building.addRoom(meetingRoom);
        building.addRoom(kitchen);
        building.addRoom(office);

        building.printBuilding();

        System.out.println();
        System.out.println("========================================");
        System.out.println();

        ArrayList<Animal> animals = new ArrayList<>();
        animals.add(new Lion("Simba"));
        animals.add(new Rabbit("Snowy"));
        animals.add(new Wolf("Fang"));
        animals.add(new Lion("Mufasa"));

        System.out.println("=== Fight 1 ===");
        Contest fight1 = new Contest(animals.get(0), animals.get(1));
        while (fight1.getWinner() == null) {
            fight1.playRound();
        }
        System.out.println("Winner: " + fight1.getWinner());
        System.out.println();

        System.out.println("=== Fight 2 ===");
        Contest fight2 = new Contest(animals.get(2), animals.get(3));
        while (fight2.getWinner() == null) {
            fight2.playRound();
        }
        System.out.println("Winner: " + fight2.getWinner());
    }
}