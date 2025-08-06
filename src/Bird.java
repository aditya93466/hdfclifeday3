public abstract class Bird extends Animal{
    public Bird() {
        super();
    }

    public Bird(String name) {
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
    public abstract void eat();


    @Override
    public abstract void makeNoise();

    @Override
    public abstract void roam();
}
