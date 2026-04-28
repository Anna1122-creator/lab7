
public class WashingProgram {
    public double price;
    public int time;
    public int water;

    public WashingProgram(double p, int t, int w) {
        price = p;
        time = t;
        water = w;
    }

    public void startWash() {
        System.out.println("Мийка почалася. Час: " + time + " хв.");
    }

    public double totalCost(int discount) {
        return (price * water) - discount;
    }
}