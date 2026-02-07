error id: file:///D:/work/java_practice/map_filter_reduce_sorted.java:java/lang/Integer#
file:///D:/work/java_practice/map_filter_reduce_sorted.java
empty definition using pc, found symbol in pc: java/lang/Integer#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 298
uri: file:///D:/work/java_practice/map_filter_reduce_sorted.java
text:
```scala
// #99 MAP FILTER REDUCE SORTED

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class map_filter_reduce_sorted {
    public static void main(String[] args)
    {
        List<Integer> nums = Arrays.asList(4,5,7,2,3,9,8);

        Predicate<I@@nteger> p = new Predicate<Integer>()
        {
            public boolean test(Integer n)
            {
                return n%2==0 ? true : false;
            }
        };

        int result1 = nums.stream()
                         .filter(p)
                         .map(n -> n+2)
                         .reduce(0, (c,e) -> c+e);

        System.out.println("chaining stream functions: " + result1); 
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/lang/Integer#