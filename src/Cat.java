public class Cat extends Animal{

    public Cat(String name) {
        super(name);
    }

    @Override
    public void eat() {
        System.out.println(getName()+" likes to eat fish");
    }

    @Override
    public void roam() {
        System.out.println(getName()+" loves to roam in the bedroom");
    }

    @Override
    public void makeNoise() {
        System.out.println(getName()+" Meow Meow");
    }
}