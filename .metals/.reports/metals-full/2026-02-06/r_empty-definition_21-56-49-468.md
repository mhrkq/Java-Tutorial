error id: file:///D:/work/java_practice/runnable_vs_thread.java:_empty_/St#
file:///D:/work/java_practice/runnable_vs_thread.java
empty definition using pc, found symbol in pc: _empty_/St#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 730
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
    public static void main(St@@)
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/St#