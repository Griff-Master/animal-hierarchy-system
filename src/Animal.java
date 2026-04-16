public class Animal {
    private String name;
    private int age;
    private String color;

    public Animal(String name, int age, String color){
        this.name = name;
        this.age = age;
        this.color = color;
    }
    //Getters
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public String getColor(){
        return color;
    }
    // Setters
    public void setName(String name){
        this.name = name;
    }
    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        }else{
            System.out.println("Invalid age!");
        }
    }
    public void setColor(String color){
        this.color = color;
    }
    public void makeSound(){
        System.out.println(name + " makes a generic animal sound");
    }
    public void move(){
        System.out.println( name + " moves in general  way");

    }
    public void displayInfo(){
        System.out.println("Name: " + name + ", Age: " + age + ", Color: " + color);
    }
}
