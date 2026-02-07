error id: file:///D:/work/java_practice/set.java:_empty_/You#
file:///D:/work/java_practice/set.java
empty definition using pc, found symbol in pc: _empty_/You#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 1020
uri: file:///D:/work/java_practice/set.java
text:
```scala
// #93 SET

import java.util.Set;
import java.util.HashSet;
import java.util.TreeSet;
import java.util.Iterator;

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
            System.out.println(n);
        }

        Set<Integer> nums1 = new TreeSet<Integer>();
        nums1.add(45);
        nums1.add(92);
        nums1.add(27);
        nums1.add(0);

        // numbers are now printed in ascending order
        System.out.println("treeset: ");
        for(Integer n : nums1)
        {
            System.out.println(n);
        }

        // Use an explicit iterator only when:

Y@@ou need to call iterator.remove()

You’re doing complex conditional traversal

You’re interacting with legacy APIs
        System.out.println("iterator: ");
        Iterator<Integer> values = nums1.iterator();

        while(values.hasNext())
        {
            System.out.println(values.next());
        }
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/You#