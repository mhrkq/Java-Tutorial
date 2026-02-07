error id: file:///D:/work/java_practice/map_filter_reduce_sorted.java:java/lang/System#out.
file:///D:/work/java_practice/map_filter_reduce_sorted.java
empty definition using pc, found symbol in pc: java/lang/System#out.
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 471
uri: file:///D:/work/java_practice/map_filter_reduce_sorted.java
text:
```scala
// #99 MAP FILTER REDUCE SORTED

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class map_filter_reduce_sorted {
    public static void main(String[] args)
    {
        List<Integer> nums = Arrays.asList(4,5,7,2,3,9,8);

        int result1 = nums.stream()
                         .filter(n -> n%2==0)
                         .map(n -> n+2)
                         .reduce(0, (c,e) -> c+e);

        System.out@@.println("chaining stream functions: " + result1); 
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/lang/System#out.