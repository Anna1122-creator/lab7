public class Main {
    public static void main(String[] args) {
        Car myCar = new Car(80, 40, 2018);
        WashingProgram luxeWash = new WashingProgram(5.5, 20, 50);
        Dryer luxeDryer = new Dryer(50, 3, 100);

        myCar.info();
        luxeWash.startWash();
        luxeDryer.run(1);

        System.out.println("Cost: " + luxeWash.totalCost(10));
        System.out.println("Power: " + luxeDryer.calcPower());
    }
}