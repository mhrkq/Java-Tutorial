error id: file:///D:/work/java_practice/set.java:java/util/Set#
file:///D:/work/java_practice/set.java
empty definition using pc, found symbol in pc: java/util/Set#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 145
uri: file:///D:/work/java_practice/set.java
text:
```scala
// #93 SET

import java.util.Set;
import java.util.HashSet;

public class set {
    public static void main(String[] args)
    {
        @@Set<Integer> nums = new HashSet<Integer>();
        nums.add(45);
        nums.add(92);
        nums.add(27);
        nums.add(92);
        nums.add(0);

        // notice no repeat values
        // each print will be of a different sequence
        // set does not support index value
        System.out.println("hashset: ");
        for(Object n : nums)
        {
            System.out.println(n);
        }
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/util/Set#