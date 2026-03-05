import java.util.ArrayList;

public class Room {
    String name;
    ArrayList<Lamp> lamps;
    ArrayList<Window> windows;

    public Room(String name) {
        this.name = name;
        this.lamps = new ArrayList<>();
        this.windows = new ArrayList<>();
    }

    public void addLamp(Lamp lamp) {
        lamps.add(lamp);
    }

    public void addWindow(Window window) {
        windows.add(window);
    }

    public int getLampCount() {
        return lamps.size();
    }

    public int getTotalWatt() {
        int total = 0;
        for (int i = 0; i < lamps.size(); i++) {
            total = total + lamps.get(i).watt;
        }
        return total;
    }

    public int getTotalWindowArea() {
        int total = 0;
        for (int i = 0; i < windows.size(); i++) {
            total = total + windows.get(i).getAreaCm2();
        }
        return total;
    }

    public void printRoom() {
        System.out.println(name + " (" + lamps.size() + " lamps, " + windows.size() + " windows)");

        System.out.print("  Lamps: ");
        for (int i = 0; i < lamps.size(); i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(lamps.get(i));
        }
        System.out.println(" (total: " + getTotalWatt() + "W)");

        System.out.print("  Windows: ");
        for (int i = 0; i < windows.size(); i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(windows.get(i));
        }
        System.out.println();
    }
}