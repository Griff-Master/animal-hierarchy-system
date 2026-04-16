public class Main {
    public static void main(String[] args){
        Animal animal = new Animal("GenericAnimal", 5, "Brown");
        Mammal mammal = new Mammal("Elephant", 10 , "Grey" ,false);
        Dog dog = new Dog("Buddy",3, "Black", true, "Labrador", true);
        Cat  cat = new Cat("Ollie", 4, "White", true,true);
        Bird bird = new Bird("Parrot", 2, "Green", true);
        PoliceDog policeDog = new PoliceDog("Rex", 4, "Brown", true, "German Shepherd", true, "Security");

        System.out.println("\n-------Display Info -------");
        animal.displayInfo();
        mammal.displayInfo();
        dog.displayInfo();
        cat.displayInfo();
        bird.displayInfo();
        policeDog.displayInfo();
        System.out.println("-----------------------------");

        System.out.println("\n ------- MAKE SOUND------");
        animal.makeSound();
        dog.makeSound();
        cat.makeSound();
        policeDog.makeSound();
        System.out.println("----------------------------");

        System.out.println("\n------------MOVE----------");
        animal.move();
        mammal.move();
        bird.move();
        System.out.println("-----------------------------");

        System.out.println("\n---- UNIQUE METHODS-------");
        mammal.feedYoungWithMilk();
        dog.fetch();
        cat.scratch();
        bird.layEggs();
        policeDog.detect();
        System.out.println("--------------------------------");

        System.out.println("\n------ POLYMORPHISM---------");
        Animal ref1 = dog;
        Mammal ref2 =dog;

        ref1.makeSound();
        ref2.move();
        System.out.println("--------------------------------");

        System.out.println("\n------ INSTANCE CHECKS--------");
        System.out.println("Dog is Animal   : " + (dog instanceof Animal));
        System.out.println("Dog is Mammal   : " + (dog instanceof Mammal));
        Animal a1 = cat;
        Animal a2 = bird;
        System.out.println("Cat is Dog      : " + (a1 instanceof Dog));
        System.out.println("Bird is Mammal  : " + (a2 instanceof Mammal));
        System.out.println("PoliceDog is Dog: " + (policeDog instanceof Dog));
        System.out.println("-----------------------------------");
    }

}
