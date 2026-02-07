class conversion {
    public static void main(String[] args) {
        byte b = 127;

        System.out.println(b); // does not work if value of b is >256 as max value of byte is 256

        int a = b;

        System.err.println(a);

        byte k = (byte)a;

        System.out.println(k);

        int a1 = 257;

        byte k1 = (byte)a1;

        System.out.println(k1); //system will do a modulus division and return the remainder

        float f = 5.6f;
        int t = (int)f;

        System.out.println(t); // drops the decimal and returns 5

        byte a2 = 10;
        byte b1 = 30;

        int result = a2 * b1; //type promotion: value of result > 256, so its promoted from byte to int

        System.out.println(result);
    }
}
