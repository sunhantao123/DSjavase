package segment7;

public class ThreadCountDemo {
    public static void main(String[] args) {
        ThreadGroup currentGroup = Thread.currentThread().getThreadGroup();
        ThreadGroup parentGroup = currentGroup.getParent();



        int threadCount = 0;
        Thread[] threads = new Thread[
               100 ];
        currentGroup.enumerate(threads);

        System.out.println("当前线程");
        for (Thread t : threads){
            if (t!=null){
                System.out.println("- " + t.getName() + " (状态：" + t.getState() + ")");
                threadCount++;
         // 计算线程总数（简化实现）
//                int threadCount = 0;
//                Thread[] threads = new Thread[100];
//                currentGroup.enumerate(threads);
//
//                System.out.println("当前Java程序中的线程：");
//                for (Thread t : threads) {
//                    if (t != null) {
//                        System.out.println("- " + t.getName() + " (状态：" + t.getState() + ")");
//                        threadCount++;
//                    }
//                }

                System.out.println("总线程数：" + threadCount + "个");
            }
        }
    }
}
