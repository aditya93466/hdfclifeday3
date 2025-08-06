public class Bat extends Animal{
    public Bat() {
        super();
    }

    public Bat(String name) {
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
        System.out.println(getName()+" loves fruits");
    }
    @Override
    public void makeNoise() {
        System.out.println(getName()+" says shhhhhh");
    }

    @Override
    public void roam() {
        System.out.println(getName()+" moves out in the dark");
    }
}