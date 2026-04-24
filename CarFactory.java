public class CarFactory {

    public static Car createCar(EngineType type) {
        switch (type) {
            case GAS:
                return new Car(new GasolineEngine());
            case ELECTRIC:
                return new Car(new ElectronicEngine());
            case HYBRID:
                return new Car(new MixedHybridEngine());
            default:
                throw new IllegalArgumentException("Invalid engine type");
        }
    }
}