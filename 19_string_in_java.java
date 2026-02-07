class string_in_java {
    public static void main(String[] args) {
        
        String name = "Bob"; 
        // stored in string pool, special memory for literals
        // if another variable uses "Bob", it will reuse the same object
        // more memory efficient, preferred method

        String strobj = new String("Sif"); // creating a string object

        System.out.println("hello " + strobj);

        System.out.println(strobj.charAt(1));

        System.out.println(strobj.concat(" Starr"));

    }
}
