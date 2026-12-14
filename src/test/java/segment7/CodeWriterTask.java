package segment7;

public class CodeWriterTask implements Runnable{
    @Override
    public void run(){
        System.out.println("写代码任务开始执行...");
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println("正在写第" + i + "行代码...");
                Thread.sleep(500); // 模拟写代码需要时间
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("写代码任务完成！");
    }

}
