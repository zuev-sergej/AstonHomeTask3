package Decorator;

public class CarAlarm extends Addition {
    private static final int ALARM_COST = 400;

    public CarAlarm(Car car) {
        super(car);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", автомобильная сигнализация";
    }

    @Override
    public int cost() {
        return decoratorCar.cost() + 400;
    }
}
