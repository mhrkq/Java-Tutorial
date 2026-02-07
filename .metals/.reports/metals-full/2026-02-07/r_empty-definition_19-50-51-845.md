error id: file:///D:/work/java_practice/comparator_vs_comparable.java:_empty_/Student#age.
file:///D:/work/java_practice/comparator_vs_comparable.java
empty definition using pc, found symbol in pc: _empty_/Student#age.
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 202
uri: file:///D:/work/java_practice/comparator_vs_comparable.java
text:
```scala
// #95 COMPARATOR VS COMPARABLE

// comparator = sort using your own logic

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class @@Student
{
    int age;
    String name;

    
}

public class comparator_vs_comparable {
    public static void main(String[] args)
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
        nums1.add(58);
        nums1.add(39);
        nums1.add(32);
        nums1.add(12);
        nums1.add(95);
        nums1.add(71);

        // compares the 2nd number in each element
        // array will be sorted by ascending order of 2nd numbers
        Collections.sort(nums1, com);

        System.out.println("using comparator: " + nums1);
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/Student#age.