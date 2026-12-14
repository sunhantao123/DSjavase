package segment7;

public class CodeWriter extends Thread {
    @Override
    public void run(){
        System.out.println("线程开始工作....");
        for (int i=1;i<=5;i++){
            System.out.println("正在写第"+i+"行代码");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

}
