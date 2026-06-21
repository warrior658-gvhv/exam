package m3;

class FirstThread extends Thread {

    public void run() {

        synchronized(this) {

            try {

                System.out.println("FirstThread is waiting...");

                // wait() method
                wait();

                System.out.println("FirstThread resumed execution");

            } catch(Exception e) {

                System.out.println(e);
            }
        }
    }
}

class SecondThread extends Thread {

    FirstThread t1;

    // Constructor
    SecondThread(FirstThread t) {

        t1 = t;
    }

    public void run() {

        try {

            // Delay for few seconds
            Thread.sleep(3000);

        } catch(Exception e) {

            System.out.println(e);
        }

        synchronized(t1) {

            System.out.println("SecondThread calls notifyAll()");

            // notifyAll() method
            t1.notifyAll();
        }
    }
}

public class q73 {

    public static void main(String args[]) {

        FirstThread t1 = new FirstThread();

        SecondThread t2 = new SecondThread(t1);

        t1.start();

        t2.start();
    }
}

// Output
// FirstThread is waiting...
// SecondThread calls notifyAll()
// FirstThread resumed execution

// Explanation
// wait() pauses the first thread and releases the lock.
// sleep(3000) pauses second thread for 3 seconds.
// notifyAll() wakes up waiting thread(s).
// synchronized block is necessary while using wait() and notifyAll().
