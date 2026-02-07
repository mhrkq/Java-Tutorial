error id: file:///D:/work/java_practice/threads.java:
file:///D:/work/java_practice/threads.java
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 634
uri: file:///D:/work/java_practice/threads.java
text:
```scala
// #85 THREADS and#86 MULTIPLE THREADS

// sw
// os
// hardware - cpu (processing), ram (temp memory)

// dividing a task to the smallest unit
// 1 task can have multiple threads running at the same time in parallel

class A {
    public void show()
    {
        for(int i=0;i<10;i++)
        {
            System.out.println("hi");
        }
    }
}

class B {
    public void show()
    {
        for(int i=0;i<10;i++)
        {
            System.out.println("hello");
        }
    }
}

public class threads {
    public static void main(String a[])
    {
        A obj1 = new A();
        B obj2@@ = new B();

        obj1.show();
        obj2.show();
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: 