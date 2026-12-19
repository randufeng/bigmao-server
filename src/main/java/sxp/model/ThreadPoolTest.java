package sxp.model;

import com.sun.org.apache.xpath.internal.operations.Plus;

public class ThreadPoolTest {
    public static void main(String[] args) {
        Thread thread1 = new Thread(new PlusNum(5));
        thread1.start();
        Thread thread2 = new Thread(new PlusNum(10));
        thread2.start();
    }

    public static void testThread(){

    }

    static class PlusNum implements Runnable{

        private Integer num ;

        public PlusNum(Integer num) {
            this.num = num;
        }


        @Override
        public void run() {
            System.out.println("现在的thread的名称1"+Thread.currentThread().getName());
            Integer result = num*num;
            System.out.println("结果是"+result);
            System.out.println("结束的线程名称"+Thread.currentThread().getName());

        }
    }
}
