class relational_operators {
    public static void main(String[] args) {
        
        // #10 RELATIONAL OPERATORS

        int x = 6;
        int y = 5;
        boolean result = x < y;
        // System.out.println(result);
        System.out.printf("%d < %d: %b%n", x, y, result);

        int z1 = 21;
        int z2 = 21;
        boolean resultz = z1 == z2;
        // System.out.println(resultz);
        System.out.printf("%d == %d: %b%n", x, y, resultz);

        int z3 = 17;
        int z4 = 18;
        boolean resultza = z3 != z4;
        // System.out.println(resultza);
        System.out.printf("%d != %d: %b%n", x, y, resultza);

        int z5 = 71;
        int z6 = 190;
        boolean resultzb = z5 >= z6;
        // System.out.println(resultzb);
        System.out.printf("%d >= %d: %b%n", x, y, resultzb);

    }
}
