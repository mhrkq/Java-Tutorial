// #97 forEach METHOD

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class forEach {
    public static void main(String[] args)
    {
        List<Integer> nums = Arrays.asList(4,5,7,2,3,9,8);

        System.out.println("nums: " + nums);

        // forEach method takes an object of a Consumer
        Consumer<Integer> con = n -> System.out.println(n);

        // Consumer<Integer> con = new Consumer<Integer>() 
        // {
        //     public void accept(Integer n)
        //     {
        //         System.out.println(n);
        //     }
        // };

        // forEach is part of List interface
        // forEach + lambda - good for simple actions (logging, printing)
        System.out.println("using forEach: ");
        nums.forEach(con);
    }
}
