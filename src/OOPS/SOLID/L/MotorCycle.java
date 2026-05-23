package OOPS.SOLID.L;

interface Drivable{
    void start();
    void drive();
}

interface Flyable{
    void fly();
}
class Bike implements Drivable{

    @Override
    public void start() {

    }

    @Override
    public void drive() {

    }
}

class Drone implements Flyable{

    @Override
    public void fly() {

    }
}

public class MotorCycle {
}
