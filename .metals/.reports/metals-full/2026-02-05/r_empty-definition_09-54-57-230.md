error id: file:///D:/work/java_practice/threads.java:java/lang/Thread#getPriority().
file:///D:/work/java_practice/threads.java
empty definition using pc, found symbol in pc: java/lang/Thread#getPriority().
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 1089
uri: file:///D:/work/java_practice/threads.java
text:
```scala
// #85 THREADS and#86 MULTIPLE THREADS

// sw
// os
// hardware - cpu (processing), ram (temp memory)

// n cores = n threads able to run at the same time

// dividing a task to the smallest unit
// 1 task can have multiple threads running at the same time in parallel

// have to make normal objects become threads to make them run in parallel instead of sequence

// scheduler = time sharing, allocates time for a thread to execute

class A extends Thread
{
    public void run() // threads need to have a run method
    {
        // for(int i=0;i<10;i++)
        for(int i=0;i<500;i++) // see the difference
        {
            System.out.println("hi");
        }
    }
}

class B extends Thread
{
    public void run()
    {
        // for(int i=0;i<10;i++)
        for(int i=0;i<500;i++)
        {
            System.out.println("hello");
        }
    }
}

public class threads {
    public static void main(String a[])
    {
        A obj1 = new A();
        B obj2 = new B();

        System.out.println("Obj1 thread priority" + obj1.@@getPriority());
        obj1.start();
        obj2.start();
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/lang/Thread#getPriority().