
public class Cat extends Mammal{
    private boolean likesMilk;

    public Cat(String name, int age, String color, boolean hasFur, boolean likesMilk){
        super(name, age, color, hasFur);
        this.likesMilk = likesMilk;
    }
    @Override
    public void makeSound(){
        System.out.println(getName() + " meows: Meow!");
    }
    public void scratch(){
        System.out.println(getName() + "  scratches furniture.");
    }
}
