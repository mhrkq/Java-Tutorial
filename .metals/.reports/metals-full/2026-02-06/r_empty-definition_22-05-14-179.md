error id: file:///D:/work/java_practice/runnable_vs_thread.java:
file:///D:/work/java_practice/runnable_vs_thread.java
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 75
uri: file:///D:/work/java_practice/runnable_vs_thread.java
text:
```scala
// 88 RUNNABLE VS THREAD

// Thread is a class that implements Runnable
@@Thread is a class in Java (java.lang.Thread).

It represents an actual thread of execution.

You can create a thread by extending the Thread class and overriding its run() method

// Runnable is a functional interface with a single method run().
// It represents a task that can be executed by a thread.
// You implement Runnable and pass it to a Thread object

class Z
{

}

class A implements Runnable
{
    public void run()
    {
        for(int i=0;i<200;i++)
        {
            System.out.println("hi");
            try{
                Thread.sleep(10);
            } catch (InterruptedException e) { e.printStackTrace();}
        }
    }
}

class B implements Runnable
{
    public void run()
    {
        for(int i=0;i<200;i++)
        {
            System.out.println("hello");
            try{
                Thread.sleep(10);
            } catch (InterruptedException e) {e.printStackTrace();}
        }
    }
}

public class runnable_vs_thread{
    public static void main(String[] args)
    {
        Runnable obj1 = new A();
        Runnable obj2 = new B();

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();
    }
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: 