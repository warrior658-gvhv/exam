package m3;

class MyThread extends Thread {

    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println(
                Thread.currentThread().getName() +
                " : " + i
            );
        }
    }
}

public class q74 {

    public static void main(String args[]) {

        // Creating thread objects
        MyThread t1 = new MyThread();

        MyThread t2 = new MyThread();

        // Assigning names
        t1.setName("Thread-1");

        t2.setName("Thread-2");

        // Starting threads
        t1.start();

        t2.start();
    }
}
// Output

// (Output may vary)

// Thread-1 : 1
// Thread-2 : 1
// Thread-1 : 2
// Thread-2 : 2
// ...