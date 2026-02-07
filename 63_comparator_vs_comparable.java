// #95 COMPARATOR VS COMPARABLE

// comparator = sort using your own logic

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student implements Comparable<Student> // gives the class the ability to compare itself
{
    int age;
    String name;

    // use Source Action to auto generate
    public Student(int age, String name) {
        this.age = age;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student [age=" + age + ", name=" + name + "]";
    }

    @Override
    public int compareTo(Student that) {
        if(this.age > that.age)
                    return 1; // swap i and j positions
                else
                    return -1; // do not swap
    }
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

        // sort using your own logic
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
        // Integer class implements Comparable, so sort works with int by default
        Collections.sort(nums1, com);

        System.out.println("using comparator: " + nums1);

        Comparator<Student> comstud = (i, j) -> i.age > j.age ? 1 : -1; // ternary operator + lambda function
            // {
                // if(i.age > j.age)
                //     return 1; // swap i and j positions
                // else
                //     return -1; // do not swap
                
            // };

        List<Student> studs = new ArrayList<>();
        studs.add(new Student(24, "Nathan"));
        studs.add(new Student(29, "Sarah"));
        studs.add(new Student(20, "Timmy"));
        studs.add(new Student(25, "Pris"));
        studs.add(new Student(23, "Jones"));

        // Collections.sort(studs, comstud);
        Collections.sort(studs); // now do not need comparator object to sort array of Students, as Student class implements Comparable
        // students will be sorted by ascending age
        for(Student stud : studs)
        {
            System.out.println(stud);
        }
    }
}
