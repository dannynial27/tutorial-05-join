// File path: src/main/java/my/uum/PrimeThread1.java
package my.uum;

public class PrimeThread1 extends Thread {
    private int start;
    private int end;
    private int primeSum = 0;

    public PrimeThread1(int start) {
        this.start = start;
        this.end = start + 5;
    }

    @Override
    public void run() {
        for (int i = start; i < end; i++) {
            if (isPrime(i)) {
                System.out.println("Thread-1: " + i);
                primeSum += i;
            }
        }
    }

    public int getPrimeSum() {
        return primeSum;
    }

    private boolean isPrime(int num) {
        if (num <= 1) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }
}
