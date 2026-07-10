package com.wy.面试.多线程交替输出;

class TestSynchronized {
    private static final Object LOCK = new Object();
    private static volatile int count = 1;
    private static class Out implements Runnable {
        private final int id;
        public Out(int id) {
            this.id = id;
        }
        @Override
        public void run() {
            while (count <= 150) {
                synchronized (LOCK) {
                    while (count % 3 != id) {
                        try {
                            LOCK.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                    char ch = id == 0 ? 'A' : (id == 1 ? 'B' : 'C');
                    System.out.println("Thread-" + id + ch);
                    count++;
                    LOCK.notifyAll();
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
