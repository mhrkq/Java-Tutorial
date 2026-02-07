// #43 CONSTRUCTOR #44 DEFAULT VS PARAMETERISED CONSTRUCTOR

class constructors 
{
    public static void main(String[] args) 
    {
        Human obj = new Human(); // uses default constructor

        Human obj1 = new Human(30, "Ray"); // uses parameterised constructor

        obj.setAge(67);
        obj.setName("Nate");

        System.out.println(obj.getName() + " : " + obj.getAge());

        System.out.println(obj1.getName() + " : " + obj1.getAge());

    }
}

class Human
{
    private int age;
    private String name;

    public Human() // default CONSTRUCTOR, do not need to declare data type, follows name of class
    {
        System.out.println("in constructor"); // everytime an object is created, the constructor will be called
        age = 18;
        name = "John"; // these will be the values if no assignments are given
    }
    // if you do not write this default constructor, java will write it for you in the backend
    // right click: source action - generate constructor

    public Human(int a, String n) // Parameterised CONSTRUCTOR, 
    {
        System.out.println("in constructor");
        this.age = a;
        this.name = n;
    }

    public int getAge()
    {
        return age;
    }
    public void setAge(int a)
    {
        this.age = a;
    }

    public String getName()
    {
        return name;
    }
    public void setName(String n)
    {
        this.name = n;
    }
}

// compile code: javac 26_constructors.java
//run code: java constructors