error id: file:///D:/work/java_practice/set.java:java/lang/System#
file:///D:/work/java_practice/set.java
empty definition using pc, found symbol in pc: java/lang/System#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 566
uri: file:///D:/work/java_practice/set.java
text:
```scala
// #93 SET

import java.util.Set;
import java.util.HashSet;
import java.util.TreeSet;

public class set {
    public static void main(String[] args)
    {
        Set<Integer> nums = new HashSet<Integer>();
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
            Sy@@stem.out.println(n);
        }

        Set<Integer> nums1 = new TreeSet<Integer>();
        nums1.add(45);
        nums1.add(92);
        nums1.add(27);
        nums1.add(0);
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/lang/System#