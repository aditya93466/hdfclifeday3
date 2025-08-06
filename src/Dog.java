public class Dog extends Animal {
    public Dog(String name){
        super(name);
    }

    @Override
    public void eat() {
        System.out.println(getName()+" eats Non-veg only");
    }

    public void makeNoise(){
        System.out.println(getName()+ " Woof Woof");
    }

    @Override
    public void roam() {

    }
}