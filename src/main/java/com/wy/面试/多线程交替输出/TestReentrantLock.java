package com.wy.面试.多线程交替输出;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

class TestReentrantLock {
    private static final ReentrantLock LOCK = new ReentrantLock();
    private static final Condition CONDITION_0 = LOCK.newCondition();
    private static final Condition CONDITION_1 = LOCK.newCondition();
    private static final Condition CONDITION_2 = LOCK.newCondition();
    private static volatile int count = 1;
    private static class Out implements Runnable {
        private final int id;
        public Out(int id) {
            this.id = id;
        }
        @Override
        public void run() {
            while (count <= 150) {
                LOCK.lock();
                try {
                    while (count % 3 != id) {
                        try {
                            if (id == 0) CONDITION_0.await();
                            else if (id == 1) CONDITION_1.await();
                            else CONDITION_2.await();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                    char ch = id == 0 ? 'A' : (id == 1 ? 'B' : 'C');
                    System.out.println("Thread-" + id + ch);
                    count++;
                    if (id == 0) CONDITION_1.signal();
                    else if (id == 1) CONDITION_2.signal();
                    else CONDITION_0.signal();
                } finally {
                    LOCK.unlock();
                }
            }
        }
    }
    public static void test() {
        for (int i = 0; i < 3; i++) {
            new Thread(new Out(i)).start();
        }
    }
}
