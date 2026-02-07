class for_loop {
    public static void main(String[] args) {
        
        // #19 FOR LOOP

        for(int i=1;i<=5;i++) // 3 things : instantiation, condition, increment
        {
            System.out.println("Day " + i);

            for(int j=1;j<=9;j++) 
            // you can put the int j=1 above the for loop (but the ; after it stays inside)
            // and you can put the j++ inside the for loop
            {
                System.out.println(" " + (j+7) + " - " + (j+8));
                // put j+7 inside brackets so that it does addition instead of concatanation
            }
            
        }

        
        int k=1;
        for(;k<=5;)
        {
            System.out.println("WOW" + k);
            k++;
        }
            
        }

    }

