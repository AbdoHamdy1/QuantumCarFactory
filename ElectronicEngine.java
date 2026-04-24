public class ElectronicEngine implements Engine {
    private int speed = 0;

    public void increase() {
        speed++;
    }

    public void decrease() {
        if (speed > 0) speed--;
    }

    public void updateSpeed(int carSpeed) {
        this.speed = carSpeed;
        System.out.println("Electronic Engine speed: " + speed);
    }
}