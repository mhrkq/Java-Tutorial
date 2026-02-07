error id: file:///D:/work/java_practice/stream.java:java/lang/System#
file:///D:/work/java_practice/stream.java
empty definition using pc, found symbol in pc: java/lang/System#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 246
uri: file:///D:/work/java_practice/stream.java
text:
```scala
// #96 STREAM API

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class stream {
    public static void main(String[] args)
    {
        List<Integer> nums = Arrays.asList(4,5,7,2,3,9,8);

        @@System.out.println(nums);

        int sum = 0;
        for(int n : nums)
            {
            if(n%2==0)
            {
                n = n*2;
                sum = sum + n;
            }
        }
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/lang/System#