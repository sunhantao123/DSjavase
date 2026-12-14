package segment7;


class Ticket implements Runnable {
    private int tick = 100;
    private Object lock = new Object(); // 锁对象

    @Override
    public void run() {
        while (true) {
            synchronized (lock) { // 同步代码块
                if (tick > 0) {
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    System.out.println(Thread.currentThread().getName() + "售出车票，tick号为：" + tick--);
                } else {
                    break;
                }
            }
        }
    }
    }


