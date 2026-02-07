error id: file:///D:/work/java_practice/arraylist.java:java/util/Collection#
file:///D:/work/java_practice/arraylist.java
empty definition using pc, found symbol in pc: java/util/Collection#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 364
uri: file:///D:/work/java_practice/arraylist.java
text:
```scala
// #92 ARRAYLIST

// interfaces like List, Queue, Set implements Collection interface
// ArrayList,LinkedList implements List, DeQueue implements Queue, HashSet implements Set

import java.util.Collection;
import java.util.ArrayList;
import javax.xml.transform.Source;

public class arraylist {
    public static void main(String[] args)
    {
        @@Collection nums = new ArrayList(); // ArrayList cannot store primitives, only objects
        nums.add(6); // becomes nums.add(Integer.valueOf(6)); - autoboxing
        nums.add(5);
        nums.add(8);
        nums.add(12);

        // usually you need a loop to print each element of an array, cannot print the array itself
        // but
        System.out.println("objects in array: " + nums);

        Collection<Integer> nums1 = new ArrayList<Integer>();
        nums1.add(45);
        nums1.add(27);
        nums1.add(92);
        nums1.add(0);

        for(int n : nums1)
        {
            System.out.println(n);
        }
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/util/Collection#