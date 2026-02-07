// # 94 MAP

// like dictionary in python
// Map is an interface
// key value pair
// keys - set
// values - list
// put = add a new element, if the key exists, replace
// remove
// replace

import java.util.HashMap;
import java.util.Map;

public class map {
    public static void main(String[] args)
    {
        Map<String, Integer> students = new HashMap<>();

        students.put("Thomas", 48);
        students.put("Sean", 96);
        students.put("Nigel", 82);
        students.put("Lincoln", 76);
        students.put("Ned", 64);
        students.put("Lincoln", 99); // keys are unique, print statement will print latest put values

        // notice there is no sequence
        System.out.println("students map: " + students);
        System.out.println("Nigel's marks: " + students.get("Nigel"));

        System.out.println("keyset: " + students.keySet());

        for(String key : students.keySet())
        {
            System.out.println(key + " : " + students.get(key));
        }
    }
}
