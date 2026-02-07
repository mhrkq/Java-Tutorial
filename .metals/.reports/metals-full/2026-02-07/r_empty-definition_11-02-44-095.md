error id: file:///D:/work/java_practice/race_condition.java:
file:///D:/work/java_practice/race_condition.java
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 2529
uri: file:///D:/work/java_practice/race_condition.java
text:
```scala
// #89 RACE CONDITION and #90 THREAD STATES and #91 COLLECTION API

// mutation
// changing variable values 

// mutations with multiple threads?
// e.g. 2 threads changing value of 1 variable = instability in code

// when working with threads, try to work with immutable data

// thread safe
// only 1 thread can work with a mutable variable at a time

class Counter
{
    int count;
    // public void increment()
    public synchronized void increment() // synchronized ensures that the method will be called by 1 thread at a time, so count will now == 2000
    {
        count++;
    }
}

public class race_condition {
    public static void main(String[] args) throws InterruptedException
    {
        Counter c = new Counter();

        Runnable obj1 = () ->
            {
                for(int i=0;i<1000;i++)
                {
                    c.increment();
                }
            };

        Runnable obj2 = () ->
            {
                for(int i=0;i<1000;i++)
                {
                    c.increment();
                }
            };

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();

        // without join, threads t1 and t2 will run at the same time as the print statement
        // join ensures that the 2 threads finish executing before executing the next line (print)
        // but this does not guarantee that count == 2000, count may be < 2000
        // because counter does 2 things: get value of count & increment count by 1
        // if both threads are doing this at the same time, they may get the same value of count and increment by 1, so count increases by 1 instead of 2
        t1.join();
        t2.join();

        System.out.println(c.count);
    }
}

// Thread States:
// new
// runnable
// running
// waiting
// dead

// new -- start() --> runnable -- run() --> running -- sleep() / wait() --> waiting 
// waiting -- notify() --> runnable

// deprecated, do not use
// creates instability in software
// running -- stop() --> dead
// runnable -- stop() --> dead

// Collection API
// concept

// Collection
// interface

// Collections
// class

// A framework is a set of classes and interfaces which provide a ready-made architecture.
Any group of individual objects which are represented as a single unit is known as the collection of the objects.
Collection is used to store multiple values.
Arra@@y is also used to store multiple values but it is not used in dynamic programming.
We use data structures to store and fetch the data.
Collection API is used in the java 1.2 version where you can work with all data structures by using some in-built classes.

#2
We can use an array, where the length will be fixed. We cannot expand the size of an array.
Wherever we have a specific requirement for different algorithms and structures, we can use collection API.
```


#### Short summary: 

empty definition using pc, found symbol in pc: 