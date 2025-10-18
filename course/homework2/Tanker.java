package homework2;

public class Tanker extends Transport implements Screw, Weights {
    static final String NAME = "Tanker";

    @Override
    public void PrintScrew() {
        System.out.println(NAME + "have screw");
    }

    @Override
    public void PrintWeights() {
        System.out.println(NAME + "have weights");
    }
}
