public class Main
{
	public static void main(String[] args) {
        System.out.println("Gas Car");
        Car gasCar = CarFactory.createCar(EngineType.GAS);
        gasCar.start();
        gasCar.accelerate();
        gasCar.accelerate();
        gasCar.brake();
        gasCar.stop();

        System.out.println("\nElectric Car");
        Car electricCar = CarFactory.createCar(EngineType.ELECTRIC);
        electricCar.start();
        electricCar.accelerate();
        electricCar.brake();
        electricCar.stop();

        System.out.println("\nHybrid Car");
        Car hybridCar = CarFactory.createCar(EngineType.HYBRID);
        hybridCar.start();
        hybridCar.accelerate();
        hybridCar.accelerate();
        hybridCar.brake();
        hybridCar.stop();

        System.out.println("\n Change Engine");
        hybridCar.changeEngine(new GasolineEngine());
        hybridCar.start();
        hybridCar.accelerate();
	}
}
