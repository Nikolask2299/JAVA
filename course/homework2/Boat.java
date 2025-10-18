package homework2;

public class Boat extends Transport implements Screw, Weights {
    static final String NAME = "Boat";

    @Override
    public void PrintScrew(){
        System.out.println(NAME + "have Screw");
    }

    @Override
    public void PrintWeights(){
        System.err.println(NAME + "have Weights");
    }

}
