class logical_operators {
    public static void main(String[] args) {

        // #11 LOGICAL OPERATORS

        int a = 1;
        int b = 2;
        int x = 3;
        int y = 4;

        // && - AND , || - OR , ! - NOT

        // && : T(T&T), F(T&F), F(F&T), F(F&F)
        // || : T(T&T), T(T&F), T(F&T), F(F&F)
        // ! : T(F), F(T)

        boolean r1 = a < b && x < y; // can use more than 1 && in a line
        System.out.println(r1);

        boolean r2 = a > b || x < y; // "short circuit", save time - if a > b is true, will not check if x < y
        System.out.println(r2);

        boolean r3 = b != x;
        System.out.println(r3);

        boolean r4 = a > b;
        System.out.println(!r4); // opposite of r4, because of !
        
    }
}
