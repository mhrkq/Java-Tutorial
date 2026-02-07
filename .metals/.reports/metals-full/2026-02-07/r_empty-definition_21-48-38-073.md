error id: file:///D:/work/java_practice/forEach.java:java/util/function/Consumer#
file:///D:/work/java_practice/forEach.java
empty definition using pc, found symbol in pc: java/util/function/Consumer#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 364
uri: file:///D:/work/java_practice/forEach.java
text:
```scala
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
        @@Consumer<Integer> con = new Consumer<Integer>() 
        {
            public void accept(Integer n)
            {
                System.out.println(n);
            }
        };

        // forEach is part of List interface
        // forEach + lambda - good for simple actions (logging, printing)
        System.out.println("using forEach: ");
        nums.forEach(con);
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/util/function/Consumer#