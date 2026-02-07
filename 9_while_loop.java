class while_loop {
    public static void main(String[] args) {
        
        // #17 WHILE LOOP

        int i = 1;

        while(i<=4)
        {
            System.out.println("Hi " + i);
            int j = 1;
            while(j<=3)
            {
                System.out.println("Bye " + j);
                j++;
            }
            i++;
        }

        // #17 DO WHILE LOOP

        int k = 5;

        do
        {
            System.out.println("WOO " + k);
            k++;
        }
        while(i<=4); // if does not meet condition, will run at least once
    }
}

// debug : click on run on the top left, click on start debugging