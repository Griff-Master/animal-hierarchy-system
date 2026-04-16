public class Dog extends Mammal {
    private String breed;
    private boolean isTrained;

    public Dog(String name, int age, String color,boolean hasFur, String breed, boolean isTrained){
        super(name,age,color,hasFur);
        this.breed = breed;
        this.isTrained = isTrained;
    }
    public String getBreed(){
        return breed;
    }
    public boolean isTrained(){
        return isTrained;
    }
    @Override
    public void makeSound(){
        System.out.println(getName() + " barks : Woof woof!");
    }
    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Breed: " + breed + ", Trained: " + isTrained);
    }
    public void fetch(){
        System.out.println(getName() + "  fetches a ball.");
    }
}
