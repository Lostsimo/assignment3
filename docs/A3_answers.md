# Assignment 3 - Answers

## Task 1: Refactoring

We implemented the design from Assignment 2 Task 4 (in `task4/`), with a few changes:

- **TurboCapable:** added. `Saab95` implements it, and the turbo buttons only check for `TurboCapable`, never for `Saab95`.
- **SimulationEngine:** we took the timer step, moving the cars and the wall check out of `CarController`, like we planned.
  - It became `CarModel`, which also keeps the list of cars, so the cars are no longer stored in the controller. Before, they would have been in two lists (`CarController` and `SimulationEngine`).
  - The `Timer` is started in `CarApplication` and calls `model.update()` every tick.
- **SimulationView:** added. `CarView` implements it, and `CarModel` calls `updateCars(...)` after every update. The controller no longer has a reference to the view, so the `frame.drawPanel.moveit(...)` chains are gone.
  - We made the interface smaller than planned: one method that gets the list of cars, instead of `addVehicle`, `updateVehicle`, `refresh` and `getAreaWidth/Height`.
  - The world size is given to `CarModel` in its constructor instead of being asked from the view.
- **DrawPanel:** removed `carPoints`, `addCar` and `moveit`. It draws every car at its own position, so it does not keep a copy of the positions (this replaces `VehicleSprite`).
- **Vehicle interface:** skipped. `Car` is already abstract and everything depends on `Car`, so an interface with the same methods would not change anything.
- **addTurboVehicle / a separate turbo list:** skipped, because two lists of the same cars would have to be kept in sync. The model checks `instanceof TurboCapable` instead.

## Task 2: Model-View-Controller

Deviations from MVC in the original user interface:

1. **There was no model class.** The list of cars lived in `CarController`, so the controller held the model's data.
2. **The controller was not thin.** The `TimerListener` inside `CarController` moved the cars every tick, which is domain logic.
3. **The controller told the view what to draw.** `frame.drawPanel.moveit(...)` and `frame.drawPanel.repaint()`: the controller depends on the view and reaches through it (Law of Demeter).
4. **The view was not dumb.** `CarView` built all the buttons, kept `gasAmount` and had a reference to the controller, so the view depended on the controller. A view should only show the model.
5. **The view kept a copy of the model.** `DrawPanel` had its own list of points, in the same order as the cars. The same information was in two places.
6. **The application was mixed into the others.** `CarApplication` reached into `cc.cars`, `cc.frame` and `cc.frame.drawPanel`.

Smarter, dumber, thinner:

- The **model** should be smarter: the cars should live in it, and moving and walls are its job.
- The **view** should be dumber: no buttons, no controller reference, just draw the cars.
- The **controller** should be thinner: only turn button presses into calls on the model.

What our A2 design (and Task 1) fixed and what it did not:

- **Fixed:**
  - Point 1: the cars now live in `CarModel`.
  - Point 2: the timer step and walls moved out of the controller.
  - Point 3: the controller no longer knows the view; the model updates it through the `SimulationView` interface.
  - Point 5: `DrawPanel` draws from the cars and keeps no copy of the positions.
- **Not fixed:**
  - Point 4: the buttons and `gasAmount` are still in `CarView`, and `CarView` still has a reference to the controller. So the view is not dumb, and it depends on the controller.
  - The view is also more than one thing: the window, the buttons and the drawing are all in `CarView`.
  - Everything is still in one package, so nothing stops the model from depending on the view.

New design (see `task2_mvc_design.png`):

- **model** (package `model`): `Car`, `Volvo240`, `Saab95`, `Movable`, `TurboCapable`, `CarModel` and the `SimulationView` interface. The interface belongs to the model, because the model is the one calling it. The model does not import anything from `view` or `controller`.
- **view** (package `view`): `DrawPanel`. It implements `SimulationView` and draws the cars it gets. It knows nothing about the controller.
- **controller** (package `controller`): `CarController`. It becomes the panel with the spinner and the buttons (moved out of `CarView`), and each button only calls one method on `CarModel`.
- **application:** `CarApplication` creates the model, the view and the controller, connects them, puts them in a `JFrame` and starts the `Timer`. `CarView` is not needed any more. Nothing depends on the application.

## Task 3: More design patterns

TODO

## Task 4: Refactoring again

TODO

## Task 5: Extend the user interface

TODO
