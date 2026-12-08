import java.util.ArrayList;
import java.util.List;

public class CarModel {
    private final List<Car> cars = new ArrayList<>();
    private SimulationView view;

    // the largest x and y a car can have before it hits a wall
    private final int maxX;
    private final int maxY;

    public CarModel(int maxX, int maxY) {
        this.maxX = maxX;
        this.maxY = maxY;
    }

    public void setView(SimulationView view) {
        this.view = view;
    }

    private void updateView() {
        if (view != null) {
            view.updateCars(new ArrayList<>(cars));
        }
    }

    public void addCar(Car car) {
        cars.add(car);
        updateView();
    }

    // called once every timer tick
    public void update() {
        for (Car car : cars) {
            car.move();
            checkWalls(car);
        }
        updateView();
    }

    // stop, turn around and start again if the car is outside the world
    private void checkWalls(Car car) {
        double x = car.getX();
        double y = car.getY();
        if (x < 0 || x > maxX || y < 0 || y > maxY) {
            double newX = Math.max(0, Math.min(x, maxX));
            double newY = Math.max(0, Math.min(y, maxY));
            car.setPosition(newX, newY);
            car.stopEngine();
            car.turnLeft();
            car.turnLeft();
            car.startEngine();
        }
    }

    public void gas(double amount) {
        for (Car car : cars) {
            car.gas(amount);
        }
    }

    public void brake(double amount) {
        for (Car car : cars) {
            car.brake(amount);
        }
    }

    public void turboOn() {
        for (Car car : cars) {
            if (car instanceof TurboCapable) {
                ((TurboCapable) car).setTurboOn();
            }
        }
    }

    public void turboOff() {
        for (Car car : cars) {
            if (car instanceof TurboCapable) {
                ((TurboCapable) car).setTurboOff();
            }
        }
    }

    public void turnLeft() {
        for (Car car : cars) {
            car.turnLeft();
        }
    }

    public void turnRight() {
        for (Car car : cars) {
            car.turnRight();
        }
    }

    public void startAllCars() {
        for (Car car : cars) {
            car.startEngine();
        }
    }

    public void stopAllCars() {
        for (Car car : cars) {
            car.stopEngine();
        }
    }
}
