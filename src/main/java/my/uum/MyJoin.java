// File path: src/main/java/my/uum/MyJoin.java
package my.uum;

import java.util.Scanner;

public class MyJoin {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please input x: ");
        int x = scanner.nextInt();
        scanner.close();

        // Instantiate each thread with the specified range
        PrimeThread1 thread1 = new PrimeThread1(x);
        PrimeThread2 thread2 = new PrimeThread2(x + 5);
        PrimeThread3 thread3 = new PrimeThread3(x + 10);

        // Start and join threads to ensure they run in sequence
        thread1.start();
        thread1.join();

        thread2.start();
        thread2.join();

        thread3.start();
        thread3.join();

        // Display the total of all primes found by the threads
        int total = thread1.getPrimeSum() + thread2.getPrimeSum() + thread3.getPrimeSum();
        System.out.println("Total: " + total);
    }
}
