error id: file:///D:/work/java_practice/threads.java:java/lang/Thread#start().
file:///D:/work/java_practice/threads.java
empty definition using pc, found symbol in pc: java/lang/Thread#start().
found definition using semanticdb; symbol B#run().
empty definition using fallback
non-local guesses:

offset: 852
uri: file:///D:/work/java_practice/threads.java
text:
```scala
// #85 THREADS and#86 MULTIPLE THREADS

// sw
// os
// hardware - cpu (processing), ram (temp memory)

// dividing a task to the smallest unit
// 1 task can have multiple threads running at the same time in parallel

// have to make normal objects become threads to make them run in parallel instead of sequence

class A extends Thread
{
    public void run() // threads need to have a run method
    {
        for(int i=0;i<10;i++)
        {
            System.out.println("hi");
        }
    }
}

class B extends Thread
{
    public void run()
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
        B obj2 = new B();

        obj1.start();
        obj2.st@@art();
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/lang/Thread#start().