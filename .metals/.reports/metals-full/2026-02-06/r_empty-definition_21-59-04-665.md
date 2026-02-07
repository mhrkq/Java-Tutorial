error id: file:///D:/work/java_practice/runnable_vs_thread.java:java/lang/Thread#
file:///D:/work/java_practice/runnable_vs_thread.java
empty definition using pc, found symbol in pc: java/lang/Thread#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 850
uri: file:///D:/work/java_practice/runnable_vs_thread.java
text:
```scala
// 88 RUNNABLE VS THREAD

// Thread is a class that implements Runnable
class Z
{

}

class A extends Thread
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

class B extends Thread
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

        Thread t1 = new Threa@@d(obj1);
        Thread t2 = new Thread();

        t1.start();
        t2.start();
    }
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: java/lang/Thread#