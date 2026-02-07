error id: file:///D:/work/java_practice/map_filter_reduce_sorted.java:java/util/function/Function#
file:///D:/work/java_practice/map_filter_reduce_sorted.java
empty definition using pc, found symbol in pc: java/util/function/Function#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 678
uri: file:///D:/work/java_practice/map_filter_reduce_sorted.java
text:
```scala
// #99 MAP FILTER REDUCE SORTED

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class map_filter_reduce_sorted {
    public static void main(String[] args)
    {
        List<Integer> nums = Arrays.asList(4,5,7,2,3,9,8);

        Predicate<Integer> p = n -> (n%2==0);

        // Predicate<Integer> p = new Predicate<Integer>()
        // {
        //     public boolean test(Integer n)
        //     {
        //         if(n%2==0)
        //             return true;
        //         else
        //             return false;
        //     }
        // };

        @@Function<Integer, Integer> fun = new Function<Integer,Integer>() 
        {

            @Override
            public Integer apply(Integer n) {
                return n*2;
            }
            
        };

        int result1 = nums.stream()
                         .filter(p)
                         .map(fun)
                         .reduce(0, (c,e) -> c+e);

        System.out.println("chaining stream functions: " + result1); 
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/util/function/Function#