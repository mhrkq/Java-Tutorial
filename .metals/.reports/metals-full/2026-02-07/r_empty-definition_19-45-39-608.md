error id: file:///D:/work/java_practice/comparator_vs_comparable.java:java/util/ArrayList#
file:///D:/work/java_practice/comparator_vs_comparable.java
empty definition using pc, found symbol in pc: java/util/ArrayList#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 355
uri: file:///D:/work/java_practice/comparator_vs_comparable.java
text:
```scala
// #95 COMPARATOR VS COMPARABLE

// comparator = sort using your own logic

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Comparator;

public class comparator_vs_comparable {
    public static void main(String[] args)
    {
        List<Integer> nums = new Arra@@yList<>();
        nums.add(4);
        nums.add(3);
        nums.add(12);
        nums.add(9);

        Collections.sort(nums);

        System.out.println("using sort: " + nums);

        Comparator com = new Comparator<Integer>() 
        {
            public int compare(Integer i, Integer j)
            {
                if(i%10 > j%10)
                    return 1; // swap i and j positions
                else
                    return -1; // do not swap
            }
        };

        List<Integer> nums1 = new ArrayList<>();
        nums1.add(43);
        nums1.add(32);
        nums1.add(12);
        nums1.add(95);
        nums1.add(71);

        Collections.sort("using comparator: " + nums1);
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/util/ArrayList#