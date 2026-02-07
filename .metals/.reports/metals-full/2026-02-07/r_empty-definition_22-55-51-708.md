error id: file:///D:/work/java_practice/map_filter_reduce_sorted.java:_empty_/map_filter_reduce_sorted#main().
file:///D:/work/java_practice/map_filter_reduce_sorted.java
empty definition using pc, found symbol in pc: _empty_/map_filter_reduce_sorted#main().
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 144
uri: file:///D:/work/java_practice/map_filter_reduce_sorted.java
text:
```scala
// #99 MAP FILTER REDUCE SORTED

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class map_filter_@@reduce_sorted {
    public static void main(String[] args)
    {
        List<Integer> nums = Arrays.asList(4,5,7,2,3,9,8);

        System.out.println("nums: " + nums);

        // stream operations do not modify the source unless explicitly designed to do so
        Stream<Integer> s1 = nums.stream();
        Stream<Integer> s2 = s1.filter(n -> n%2==0); // this is just a pipeline that depends on s1, it does not execute immediately
        Stream<Integer> s3 = s2.map(n -> n+2);

        int result = s3.reduce(0, (c,e) -> c+e); // c = current accumulated value, e = current element in the stream
        System.out.println(result); // sum (even numbers + 2)

        int result1 = nums.stream()
                         .filter(n -> n%2==0)
                         .map(n -> n+2)
                         .reduce(0, (c,e) -> c+e);

        System.out.println("chaining stream functions: " + result1); 
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/map_filter_reduce_sorted#main().