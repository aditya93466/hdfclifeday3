public class Main {
    public static void main(String[] args) {
        Cat cat = new Cat("Mini");
        Dog dog = new Dog("Bruno");
        Ostrich el = new Ostrich("Dora");
        Fish ab = new Fish("Leo");
        Bat bat = new Bat("Mel");
        Parrot pat = new Parrot("Mittu");
        cat.eat();
        cat.roam();
        dog.eat();
        dog.makeNoise();
        el.eat();
        el.roam();
        el.makeNoise();
        cat.makeNoise();
        bat.makeNoise();
        bat.roam();
        bat.eat();
        ab.eat();
        ab.roam();
        ab.makeNoise();
        pat.eat();
        pat.roam();
        pat.makeNoise();
    }
}