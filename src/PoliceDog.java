public class PoliceDog extends Dog{
    private String duty;
    public PoliceDog(String name, int age, String color,boolean hasFur, String breed, boolean isTrained, String duty){
        super(name,age,color,hasFur, breed, isTrained);
        this.duty = duty;
    }
    @Override
    public void makeSound(){
        System.out.println(getName() + " barks loudly while on duty!");
    }
    public void detect(){
        System.out.println(getName() + " detects illegal substances.");
    }
}
