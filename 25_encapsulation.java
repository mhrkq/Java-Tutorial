// #40 ENCAPSULATION #41 GETTERS AND SETTERS #42 THIS KEYWORD

class encapsulation 
{
    public static void main(String[] args) 
    {
        Human obj = new Human();
        // obj.age = 48;
        // obj.name = "Gus";

        obj.setAge(67);
        obj.setName("Nate");

        // System.out.println(obj.name); does not work because name is private data

        System.out.println(obj.getName() + " : " + obj.getAge());

    }
}

class Human
{
    private int age; // var is only accessible in the same class
    private String name; // everytime you create an instance variable, make it private

    public int getAge()
    {
        return age;
    }
    public void setAge(int a)
    {
        this.age = a; // a is local variable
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

// right click: source action - generate getters and setters