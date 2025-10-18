package homework1;

public class Cat extends Mammal implements Wool {
    static final String NAME = "Cat";

    public Cat() {
        System.out.println("A new Cat has been created.");
    }

    @Override
    public void PrintWool() {
        System.out.println("Cat have Wool!!!");
    }
}
