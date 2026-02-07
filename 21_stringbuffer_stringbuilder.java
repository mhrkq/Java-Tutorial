// #36 STRINGBUFFER AND STRINGBUILDER

class stringbuffer_stringbuilder {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Dobby");
        System.out.println(sb.capacity()); // adds a buffer of 16 spaces : 5 + 16 = 21
        System.out.println(sb.length()); // returns 5

        sb.append(" Is Free");
        System.out.println(sb);

        String str = sb.toString(); // converts data from stringbuffer to string

        sb.deleteCharAt(2);
        System.out.println(sb);

        sb.insert(7, " Not");
        System.out.println(sb);

        sb.setLength(30);
        System.out.println(sb);

        sb.ensureCapacity(100);
    }
}

// stringbuffer is thread-safe, stringbuilder is not
