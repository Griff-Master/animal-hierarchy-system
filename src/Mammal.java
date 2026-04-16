public class Mammal extends Animal {
    private boolean hasFur;

    public Mammal(String name, int age, String color, boolean hasFur){
        super(name, age, color);
        this.hasFur = hasFur;
    }
    public boolean hasFur(){
        return hasFur;
    }

    @Override
   public void move(){
        System.out.println(getName()+ " moves on land");
    }
    public void feedYoungWithMilk(){
        System.out.println(getName() + " feeds its young with milk");
    }
}
