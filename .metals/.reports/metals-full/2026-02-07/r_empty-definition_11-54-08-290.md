error id: file:///D:/work/java_practice/set.java:java/io/PrintStream#println(+9).
file:///D:/work/java_practice/set.java
empty definition using pc, found symbol in pc: java/io/PrintStream#println(+9).
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 1085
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
        for(Object n : nums1)
        {
            System.out.println(n);
        }

        Iterator<Integer> values = nums1.iterator();

        while(values.hasNext())
        {
System.out.printl@@n(values.next());
        }
        

    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/io/PrintStream#println(+9).