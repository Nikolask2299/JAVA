package homework1;

public class Fish extends Animal implements Water {
    static final String NAME = "fish";

    @Override
    public void PrintWater() {
        System.out.println("Fish lives in water");
    }
}
