import java.util.ArrayList;

public class Building {
    String name;
    ArrayList<Room> rooms;

    public Building(String name) {
        this.name = name;
        this.rooms = new ArrayList<>();
    }

    public void addRoom(Room room) {
        rooms.add(room);
    }

    public int getTotalLampCount() {
        int total = 0;
        for (int i = 0; i < rooms.size(); i++) {
            total = total + rooms.get(i).getLampCount();
        }
        return total;
    }

    public int getTotalWatt() {
        int total = 0;
        for (int i = 0; i < rooms.size(); i++) {
            total = total + rooms.get(i).getTotalWatt();
        }
        return total;
    }

    public void printBuilding() {
        System.out.println("=== " + name + " ===");
        System.out.println();
        for (int i = 0; i < rooms.size(); i++) {
            rooms.get(i).printRoom();
            System.out.println();
        }
        System.out.println("Total: " + getTotalLampCount() + " lamps, " + getTotalWatt() + "W");
    }
}