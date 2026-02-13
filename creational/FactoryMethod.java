// ===================== Bad Example =======================
class BadVehicleFactory {

    public static Vehicle create(String type) {
        if (type.equals("car")) return new Car();
        if (type.equals("truck")) return new Truck();
        throw new RuntimeException();
    }
}
// Every new vehicle → modify factory → OCP violation.

// ===================== Good Example =======================
interface Vehicle {
    void drive();
}

class Car implements Vehicle{
    public void drive(){
        System.out.println("driving car");
    }
}

class Truck implements Vehicle{
    public void drive(){
        System.out.println("driving truck");
    }
}

abstract class Logistics{
    abstract Vehicle createVehicle();

    public void deliver(){
        Vehicle v = createVehicle();
        v.drive();
    }
}

class RoadLogistics extends Logistics{
    Vehicle createVehicle(){
        return new Truck();
    }
}

class CityLogistics extends Logistics{
    Vehicle createVehicle(){
        return new Car();
    }
}
// No modification
// Extend by adding subclass
// True OCP  