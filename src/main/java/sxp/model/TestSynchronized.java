package sxp.model;

import lombok.Data;

@Data
public class TestSynchronized {

    private final Object lock = new Object();

    private int count = 0;
    public void test(){
        synchronized(lock){
            count++;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        TestSynchronized testSynchronized = new TestSynchronized();

        Thread t1 = new Thread(()->{
            for(int i = 0; i<1000;i++){
                testSynchronized.test();
            }
        });

        Thread t2 = new Thread(()->{
            for(int i = 0; i<1000;i++){
                testSynchronized.test();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("最终的结果是:"+testSynchronized.getCount());

    }
}
