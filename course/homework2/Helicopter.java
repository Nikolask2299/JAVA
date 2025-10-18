package homework2;

public class Helicopter extends Transport implements Wheels, Screw, Weights {
    static final String NAME = "Helicopter";

    @Override
    public void PrintWheels() {
        System.out.println(NAME + "have wheels");
    }

    @Override
    public void PrintScrew(){
        System.out.println(NAME + "have screw");
    }
    @Override
    public void PrintWeights() {
        System.out.println(NAME + "have weights");
    }
}
