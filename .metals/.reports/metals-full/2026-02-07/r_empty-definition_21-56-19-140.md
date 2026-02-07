error id: file:///D:/work/java_practice/morestream.java:java/lang/System#out.
file:///D:/work/java_practice/morestream.java
empty definition using pc, found symbol in pc: java/lang/System#out.
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 429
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

        // whatever you do to s1 will not affect nums
        Stream<Integer> s1 = nums.stream();

        s1.forEach(n -> System.ou@@t.println(n));
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/lang/System#out.