import java.sql.SQLOutput;

public class Fish extends Animal{
    public Fish() {
        super();
    }

    public Fish(String name) {
        super(name);
    }

    @Override
    public String getName() {
        return super.getName();
    }

    @Override
    public void setName(String name) {
        super.setName(name);
    }

    @Override
    public void eat() {
        System.out.println(getName()+" eats worms and Algae");
    }

    @Override
    public void makeNoise() {
        System.out.println(getName()+" does not make any Noise");
    }

    @Override
    public void roam() {
        System.out.println(getName()+" loves to roam in side sunk vessels");
    }
}
