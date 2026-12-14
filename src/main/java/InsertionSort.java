import java.util.Arrays;

/**
 * 插入排序（Insertion Sort）——变量与循环实战
 *
 * 编译：javac -encoding UTF-8 InsertionSort.java
 * 运行：java -cp . InsertionSort
 *
 * 核心思想：把数组看成「左边已排好 + 右边没排好」，
 * 每次从右边拿一个元素，在左边找到位置插进去。
 */
public class InsertionSort {

    public static void main(String[] args) {
        int[] arr = {2, 5, 4, 6, 1};   // 测试数据：故意打乱顺序

        System.out.println("排序前：" + Arrays.toString(arr));
        insertionSort(arr);            // 调用排序算法，直接修改原数组
        System.out.println("排序后：" + Arrays.toString(arr));

        // 验证结果：检查相邻元素是否都满足「前一个 <= 后一个」
        boolean sorted = true;
        for (int k = 1; k < arr.length; k++) {
            if (arr[k - 1] > arr[k]) {
                sorted = false;
                break;
            }
        }
        System.out.println("是否升序有序：" + sorted);
    }

    /**
     * 插入排序：把你给的代码原样放在这里，只补充讲解注释。
     */
    public static void insertionSort(int[] arr) {

        // ===== 外层 for：控制「要插入哪一个」 =====
        // i 从 1 开始，因为第 0 个元素单独看天然有序，不需要插入；
        // 随着 i 增大，左边 [0, i-1] 始终是已经排好序的区间。
        for (int i = 1; i < arr.length; i++) {

            // key 保存当前要插入的值。必须先存起来：
            // 后面的后移操作会覆盖 arr[i]，不存就丢了。
            int key = arr[i];

            // j 指向「已排序区间」的最后一个元素，从它开始向左找位置。
            int j = i - 1;

            // ===== 内层 while：控制「往后挪多少」 =====
            // 两个条件缺一不可：
            //   j >= 0       —— j 减到 -1 说明已经到数组最左边，不能再往前
            //   arr[j] > key —— 左边元素比 key 大才需要后移；一旦不大于就停止
            // 注意 && 的短路特性：j 为 -1 时不会再去取 arr[-1]，避免数组越界。
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];   // 把大元素往右挪一格，空出 j 这个位置
                j--;                   // 继续向左比较
            }

            // while 结束时，j+1 就是 key 该待的位置：
            // 它左边的所有元素都 <= key，右边（原来的）都 > key。
            arr[j + 1] = key;          // 插入 key，本轮完成
        }
    }
}
