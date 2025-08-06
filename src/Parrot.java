public class Parrot extends Bird{
    public Parrot() {
        super();
    }

    public Parrot(String name) {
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
        System.out.println(getName()+" loves chilli");
    }

    @Override
    public void makeNoise() {
        System.out.println(getName()+" doesn't make noise but can repeat what we say ");
    }

    @Override
    public void roam() {
        System.out.println(getName()+" doesn't roam that much");
    }
}
