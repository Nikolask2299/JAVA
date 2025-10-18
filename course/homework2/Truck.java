package homework2;

public class Truck extends Transport implements Wheels, Weights {
    static final String NAME = "Truck";

    @Override
    public void PrintWheels() {
        System.out.println(NAME + "have Wheels");
    }
    @Override
    public void PrintWeights() {
        System.out.println(NAME + "have Weights");
    }
}
