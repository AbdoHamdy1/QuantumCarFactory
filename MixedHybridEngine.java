public class MixedHybridEngine implements Engine {

    private GasolineEngine gasolineEngine = new GasolineEngine();
    private ElectronicEngine electronicEngine = new ElectronicEngine();
    private Engine activeEngine;

    public void updateSpeed(int carSpeed) {
        if (carSpeed < 50) {
            activeEngine = electronicEngine;
        } else {
            activeEngine = gasolineEngine;
        }

        activeEngine.updateSpeed(carSpeed);
    }

    public void increase() {
        if (activeEngine != null) {
            activeEngine.increase();
        }
    }

    public void decrease() {
        if (activeEngine != null) {
            activeEngine.decrease();
        }
    }
}