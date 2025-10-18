package homework2;

public class Taxi extends Transport implements Wheels {
    static final String NAME = "Taxi";

    @Override
    public void PrintWheels() {
        System.out.println(NAME + " have wheels") ;
    }
}
