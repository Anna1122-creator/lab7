

public class Dryer {
    public int temp;
    public int speed;//speed
    public int power;

    public Dryer(int t, int s, int p) {
        temp = t;
        speed = s;
        power = p;
    }

    public void run(int mode) {
        System.out.println("Сушіння в режимі " + mode);
    }

    public int calcPower() {
        return temp * speed;
    }
}