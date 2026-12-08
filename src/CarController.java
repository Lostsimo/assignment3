/*
 * This class represents the Controller part in the MVC pattern.
 * It gets the button presses from the view and tells the model what to do.
 */

public class CarController {
    private final CarModel model;

    public CarController(CarModel model) {
        this.model = model;
    }

    // the spinner gives 0-100, the cars want 0-1
    void gas(int amount) {
        model.gas(amount / 100.0);
    }

    void brake(int amount) {
        model.brake(amount / 100.0);
    }

    void turboOn() {
        model.turboOn();
    }

    void turboOff() {
        model.turboOff();
    }

    void turnLeft() {
        model.turnLeft();
    }

    void turnRight() {
        model.turnRight();
    }

    void startAllCars() {
        model.startAllCars();
    }

    void stopAllCars() {
        model.stopAllCars();
    }
}
