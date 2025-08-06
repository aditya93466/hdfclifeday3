public class Ostrich extends Bird{
    public Ostrich() {
        super();
    }

    public Ostrich(String name) {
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
        System.out.println(getName()+" eats worms and other bugs");
    }

    @Override
    public void makeNoise() {

        System.out.println(getName()+" doesn't make any noise");
    }

    @Override
    public void roam() {

        System.out.println((getName()+" roams in tall grass and dry bushes"));
    }
}
