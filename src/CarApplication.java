import javax.swing.*;

// The delay (ms) corresponds to 20 updates/second (hz)
static final int DELAY = 50;

void main() {
    // the world is as big as the panel, minus the size of one car picture
    CarModel model = new CarModel(CarView.X - DrawPanel.CAR_WIDTH, CarView.Y - 240 - DrawPanel.CAR_HEIGHT);
    model.addCar(new Volvo240());
    model.addCar(new Saab95(0, 100));

    CarController cc = new CarController(model);

    // Start a new view and send a reference to the controller
    CarView view = new CarView("CarSim 1.0", cc);
    model.setView(view);

    // every tick the model moves the cars and updates the view
    Timer timer = new Timer(DELAY, e -> model.update());
    timer.start();
}
