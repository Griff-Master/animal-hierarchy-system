public class Bird extends Animal{
    private boolean canFly;

    public Bird(String name, int age, String color, boolean canFly){
        super(name,age,color);
        this.canFly =canFly;
    }

    @Override
   public void move() {
        if (canFly) {
            System.out.println(getName() + " flies in the sky.");
        } else {
            System.out.println(getName() + " walks on the ground.");
        }
    }
        public void layEggs(){
            System.out.println(getName() + " lays eggs.");
        }
    }

