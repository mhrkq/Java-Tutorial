// #85 THREADS, 86 MULTIPLE THREADS and #87 Thread Priority and Sleep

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
            try{
                Thread.sleep(10); // throws interruptedexception
            } catch (InterruptedException e) {e.printStackTrace();}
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
            try{
                Thread.sleep(10); // throws interruptedexception
            } catch (InterruptedException e) {e.printStackTrace();}
        }
    }
}

public class threads {
    public static void main(String[] args)
    {
        A obj1 = new A();
        B obj2 = new B();

        // 1 - 10, 1 lowest priority and 10 highest priority
        // by default all threads have normal priority of 5
        System.out.println("Obj1 thread priority: " + obj1.getPriority());

        // only suggesting to the scheduler, does not mean that it will always be executed finish first
        obj2.setPriority(Thread.MAX_PRIORITY);
        System.out.println("Obj2 thread priority:" + obj2.getPriority());

        // add a sleep between them to increase chance of no repeat hi or repeat hello prints
        obj1.start();
        try{
                Thread.sleep(2);
            } catch (InterruptedException e) {e.printStackTrace();}
        obj2.start();
    }
}
