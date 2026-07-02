package Decorator;

public abstract class Addition extends Car {
    protected final Car decoratorCar;

    protected Addition(Car decoratorCar) {
        if (decoratorCar == null) {
            throw new IllegalArgumentException("decoratorCar не может быть null");
        }
        this.decoratorCar = decoratorCar;
    }

    @Override
    public String getDescription() {
        return decoratorCar.getDescription();
    }

    @Override
    public abstract int cost();
}
