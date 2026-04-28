

public class Car {
    public int dirt;//бруд
    public int fuel;//пальне
    public int year;

    public Car(int d, int f, int y) {
        dirt = d;
        fuel = f;
        year = y;
    }

    public void info() {
        System.out.println("Авто " + year + " року. Бруд: " + dirt + "%");
    }

    public int getFuel() {
        return fuel;
    }
}