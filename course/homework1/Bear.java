package homework1;

public class Bear extends Mammal implements Wool {
    static final  String NAME = "Bear"; 

    public Bear() {
        super();
        System.out.println("Bear constructor");
    }

    @Override
    public void PrintWool() {
        System.out.println("Bear have wool!!!");
    }
}
