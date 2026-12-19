package sxp.model;

public class ThreadPoolTest2 {
    public static void main(String[] args) {
        Thread thread1 = new Thread(new PlusClass(5));
        thread1.start();
        Thread thread2 = new Thread(new PlusClass(15));
        thread2.start();
    }

    static class PlusClass implements Runnable {

        private final Integer num;

        public PlusClass(Integer num){
            this.num = num;
        }


        @Override
        public synchronized void run() {
            System.out.println(Thread.currentThread().getName());

            int result = num* num;
            System.out.println("输出结果"+result);
            System.out.println(Thread.currentThread().getName());
        }
    }


}
