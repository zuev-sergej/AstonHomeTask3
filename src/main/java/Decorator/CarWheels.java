package Decorator;

public class CarWheels extends Addition {
    private static final int WHEEL_COST = 1600;

    public CarWheels(Car car) {
        super(car);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", легкосплавные литые диски";
    }

    @Override
    public int cost() {
        return decoratorCar.cost() + 1600;
    }
}
