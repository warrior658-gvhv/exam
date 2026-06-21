package m3;

class MyThread extends Thread {

    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println(
                Thread.currentThread().getName() +
                " : " + i
            );

            // yield() method
            Thread.yield();

            try {

                // sleep() method
                Thread.sleep(1000);

            } catch(Exception e) {

                System.out.println(e);
            }
        }
    }
}

public class q63 {

    public static void main(String args[]) {

        MyThread t1 = new MyThread();

        MyThread t2 = new MyThread();

        t1.setName("Thread-1");

        t2.setName("Thread-2");

        t1.start();

        t2.start();

        // stop() method
        t1.stop();
    }
}

// Explanation of Methods
// 1. yield()
// Thread.yield();
// Temporarily pauses the current thread.
// Gives chance to other threads of same priority to execute.
// 2. sleep()
// Thread.sleep(1000);
// Suspends execution of current thread for specified time.
// Here thread sleeps for 1000 ms = 1 second.
// 3. stop()
// t1.stop();
// Terminates the thread forcibly.
// It is deprecated because it may cause inconsistent state.
// Output

// (Output may vary due to thread scheduling)

// Thread-1 : 1
// Thread-2 : 1
// Thread-2 : 2
// Thread-2 : 3
// ...
