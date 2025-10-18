package homework1;

public  class Whale extends Mammal implements Water {
    static final String NAME = "Whale";

    @Override
    public void PrintWater() {
        System.out.println("Whale lives in water");
    }
}
