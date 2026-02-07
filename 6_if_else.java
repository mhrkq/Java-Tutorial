class if_else {
    public static void main(String[] args) {
        
        // #12 IF ELSE CONDITION STATEMENTS

        int x = 18;

        if(x>10)
        {
            System.out.println(x);
            System.out.println("Hello"); // if there is multiple statements, have to put curly brackets !!
        }
        else
            System.out.println("Bye"); // indentation is optional if only 1 line !!

        int y = 4;
        int z = 10;

        if(x>10 && y>10 && z >=10)
            System.out.println("Hello00");
        System.out.println("Byeee"); // this works too !!

        // #13 IF ELSE IF CONDITION STATEMENTS

        if(x>y && x>z)
        {
            System.out.println(x);
            System.out.println("hihi");
        }
        else if(y>x && y>z) // don't have to check if y>x since x>y has failed if the code reaches this line - save time
        {
            System.out.println(y);
            System.out.println("hoho");
        }
        else
        {
            System.out.println(z);
            System.out.println("haha");
        }
    }
}
