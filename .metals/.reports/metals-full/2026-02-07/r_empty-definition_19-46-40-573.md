error id: file:///D:/work/java_practice/comparator_vs_comparable.java:java/lang/String#
file:///D:/work/java_practice/comparator_vs_comparable.java
empty definition using pc, found symbol in pc: java/lang/String#
found definition using semanticdb; symbol comparator_vs_comparable#`<init>`().
empty definition using fallback
non-local guesses:

offset: 268
uri: file:///D:/work/java_practice/comparator_vs_comparable.java
text:
```scala
// #95 COMPARATOR VS COMPARABLE

// comparator = sort using your own logic

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class comparator_vs_comparable {
    public static void main(Str@@ing[] args)
    {
        List<Integer> nums = new ArrayList<>();
        nums.add(4);
        nums.add(3);
        nums.add(12);
        nums.add(9);

        Collections.sort(nums);

        System.out.println("using sort: " + nums);

        Comparator<Integer> com = new Comparator<Integer>() 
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

empty definition using pc, found symbol in pc: java/lang/String#