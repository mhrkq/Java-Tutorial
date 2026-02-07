error id: file:///D:/work/java_practice/60_arraylist.java:java/lang/System#
file:///D:/work/java_practice/60_arraylist.java
empty definition using pc, found symbol in pc: java/lang/System#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 1264
uri: file:///D:/work/java_practice/60_arraylist.java
text:
```scala
// #92 ARRAYLIST

// interfaces like List, Queue, Set implements Collection interface
// ArrayList,LinkedList implements List, DeQueue implements Queue, HashSet implements Set

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;

public class arraylist {
    public static void main(String[] args)
    {
        Collection nums = new ArrayList(); // ArrayList cannot store primitives, only objects
        nums.add(6); // becomes nums.add(Integer.valueOf(6)); - autoboxing
        nums.add(5);
        nums.add(8);
        nums.add(12);

        // usually you need a loop to print each element of an array, cannot print the array itself
        // but
        System.out.println("objects in array: " + nums);

        // best practice: declare type of collection
        Collection<Integer> nums1 = new ArrayList<Integer>();
        nums1.add(45);
        nums1.add(27);
        nums1.add(92);
        nums1.add(0);

        System.out.println("integers in array: ");
        for(int n : nums1)
        {
            System.out.println(n);
        }

        Collection nums2 = new ArrayList(); 
        nums2.add(9);
        nums2.add(1);
        nums2.add(3);
        nums2.add(76);

        @@System.out.println("objects in array manually converted to integers: ");
        for(Object n : nums2)
        {
            int num = (Integer)n;
            System.out.println(num);
        }

        List<Integer> nums4 = new ArrayList<Integer>();
        nums4.add(234589);
        nums4.add(984134);
        nums4.add(654093);
        nums4.add(345600);

        System.out.println("nums4 is a List, so it has a get method: " + nums4.get(2));
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/lang/System#