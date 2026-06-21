package m3;

class MyThread extends Thread {

    MyThread(String name, int priority) {

        // Assign thread name
        setName(name);

        // Assign priority
        setPriority(priority);
    }

    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println(
                Thread.currentThread().getName() +
                " : " + i +
                " Priority = " +
                Thread.currentThread().getPriority()
            );
        }
    }
}

public class q57 {

    public static void main(String args[]) {

        // Creating threads with different priorities
        MyThread t1 = new MyThread("Thread-1", Thread.MIN_PRIORITY);

        MyThread t2 = new MyThread("Thread-2", Thread.NORM_PRIORITY);

        MyThread t3 = new MyThread("Thread-3", Thread.MAX_PRIORITY);

        // Starting threads
        t1.start();

        t2.start();

        t3.start();
    }
}
//Explanation
// Thread priority determines the importance of a thread to the CPU scheduler.
// Java provides priorities from 1 to 10.
// Thread.MIN_PRIORITY = 1
// Thread.NORM_PRIORITY = 5
// Thread.MAX_PRIORITY = 10
// setPriority() method is used to assign priorities.
// Higher priority threads generally get more CPU time compared to lower priority threads.