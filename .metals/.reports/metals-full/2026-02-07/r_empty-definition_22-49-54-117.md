error id: file:///D:/work/java_practice/morestream.java:java/util/stream/Stream#filter().
file:///D:/work/java_practice/morestream.java
empty definition using pc, found symbol in pc: java/util/stream/Stream#filter().
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 861
uri: file:///D:/work/java_practice/morestream.java
text:
```scala
// #98 STREAM API

import java.util.List;
import java.util.Arrays;
import java.util.stream.Stream;

public class morestream {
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

        int result = nums.stream()
                         .fil@@ter(n -> n%2==0)
                         .map(n -> n+2)
                         .reduce(0, (c,e) -> c+e);

        // System.out.println("s1 - nums using forEach: ");
        // s1.forEach(n -> System.out.println(n)); // can only use stream only once, this kills s1
        // s1.forEach(n -> System.out.println(n)); // this will result in a runtime error

        // System.out.println("s2 - only even numbers: ");
        // s2.forEach(n -> System.out.println(n)); // if line 19 is executed, the source that s2 relies on (s1) dies, so this cannot be executed
        
        // so need to build another stream
        System.out.println("s1 - nums using forEach: ");
        nums.stream().forEach(System.out::println);
        System.out.println("s2 - only even numbers: ");
        nums.stream()
            .filter(n -> n % 2 == 0)
            .forEach(System.out::println);
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/util/stream/Stream#filter().