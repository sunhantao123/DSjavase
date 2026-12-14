package segment7;

import java.util.concurrent.Callable;

public class SumCalculator implements Callable<Integer> {
    private int n;

    public SumCalculator(int n) {
        this.n = n;
    }

    @Override
    public Integer call() throws Exception{
        System.out.println("开始计算1到"+n+"的和。。。");
        int sum=0;
        for (int i=1;i<=n;i++) {
            sum += i;
            Thread.sleep(50);
        }
            System.out.println("计算完成");
            return sum;

    }

}
