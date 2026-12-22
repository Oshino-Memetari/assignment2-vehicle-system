# Vehicle Management System

## A. Project Overview

This project is a Vehicle Management System written in Java. It shows how to use inheritance, composition, aggregation and abstraction.

- Inheritance: `Car`, `Motorcycle` and `Truck` extend the abstract class `Vehicle`.
- Abstraction: `Vehicle` is abstract. It has abstract methods `startEngine()` and `stopEngine()` and a concrete method `displayInfo()`.
- Composition and aggregation: every `Vehicle` has a `Driver`. One `Driver` can be assigned to many vehicles.

## B. Class Hierarchy

### Vehicle (abstract superclass)
Fields: `brand` and `year` (protected), `driver` (private).
Methods: abstract `startEngine()` and `stopEngine()`, concrete `displayInfo()`, `getDriver()`, `setDriver()`, `displayDriver()` (checks for null).

### Car, Motorcycle, Truck (subclasses)
- `Car` adds `doors` and `fuelType`.
- `Motorcycle` adds `hasSidecar`.
- `Truck` adds `capacity` and `numAxles`.

Each constructor calls `super(brand, year)`. Each class overrides `startEngine()`, `stopEngine()` and `displayInfo()` to give its own behavior.

### Driver
Fields: `name`, `licenseNumber` (private). Method: `displayDriverInfo()`.

### Access modifiers
- `private`: fields of subclasses and the driver of a vehicle, so they can only be changed through methods.
- `protected`: `brand` and `year` in `Vehicle`, so subclasses can use them directly.
- `public`: constructors and methods.

### Main
Creates a car, a motorcycle and a truck, two drivers, and stores all vehicles in an array of `Vehicle`. A loop calls `startEngine()`, `displayInfo()`, `displayDriver()` and `stopEngine()` for each vehicle.

## C. How to Compile and Run

From the `src` folder:

    javac *.java
    java Main

## D. Screenshots

![Program output](docs/screenshots/img.png)

## E. Reflection

Inheritance simplified the design because the shared fields and methods (`brand`, `year`, `displayInfo()`) are written once in `Vehicle` and reused by all subclasses. Method overriding let each vehicle type behave in its own way, for example a truck starts a diesel engine, and the loop over the `Vehicle` array works for all types without checking the type.

The main challenge was choosing access modifiers. `protected` fields can be used by subclasses, but they are less protected than `private` ones, so I kept the extra fields of subclasses private. I also had to handle the case when a vehicle has no driver, so the code checks for `null`.