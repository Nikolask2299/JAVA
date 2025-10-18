package homework2;

public class Airplane extends Transport implements Wheels, Screw, Wings, Weights {
    static final String NAME = "Airplane";

    @Override
    public void PrintWheels() {
        System.out.println(NAME + "have wheels");
    }

    @Override
    public void PrintScrew(){
        System.out.println(NAME + "have screw");
    }

    @Override
    public void PrintWings(){
        System.err.println(NAME + "have wings");
    }

    @Override
    public void PrintWeights() {
        System.out.println(NAME + "have weights");
    }
}
