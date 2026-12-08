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

TODO

## Task 3: More design patterns

TODO

## Task 4: Refactoring again

TODO

## Task 5: Extend the user interface

TODO
