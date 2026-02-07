// #96 STREAM API

// Stream is an interface
// 

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class stream {
    public static void main(String[] args)
    {
        List<Integer> nums = Arrays.asList(4,5,7,2,3,9,8);

        System.out.println(nums);

        int sum = 0;
        // enhanced for loop - best for reading and not modifying
        for(int n : nums)
            {
            if(n%2==0)
            {
                n = n*2;
                sum = sum + n;
            }
        }

        System.out.println("sum: " + sum);

        // classic index-based loop - good for modifying elements
        for(int i=0;i<nums.size();i++)
        {
            System.out.println(i + " : " + nums.get(i));
        }

        // forEach is part of List interface
        // forEach + lambda - good for simple actions (logging, printing)
        System.out.println("using forEach: ");
        nums.forEach(n -> System.out.println(n));
    }
}
