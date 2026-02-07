// #73 LAMBDA EXPRESSION

// can only use lambda expression with functional interfaces

class lambda_expression 
{
    public static void main(String[] args) 
    {
        // Aix obj = new Aix()
        // {
        //     public void show()
        //     {
        //         System.out.println("showing");
        //     }
        // };

        Aix obj = (i, j) -> // lambda exp : telling the compiler to do the job for us
            // {
                System.out.println("obj showing " + i + " " + j);
            // }; don't need curly brackets for 1 statement

        obj.show(2,3);

        // this can be reduced to 2 lines !!

        Aix obj1 = (i, j) -> System.out.println("obj1 showing " + i + " " + j); // if only 1 variable, don't need round brackets !!
        obj1.show(5, 8);
    }
}

@FunctionalInterface
interface Aix
{
    void show(int i, int j);
}