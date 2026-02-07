class ternary_operator {
    public static void main(String[] args) {
        
        // #14 TERNARY OPERATOR ?:
        // condition ? if true : if false;

        int n = 5;
        int result = 0;

        if(n%2==0)
            result = 10;
        else
            result = 20;

        System.out.println(result);

        result = n%2==0 ? 10 : 20;

        System.err.println(result);
    }
}
