import java.util.Arrays;

/**
 * 归并排序（Merge Sort）——分治思想实战
 *
 * 核心思路：先把数组不断对半拆分到只剩 1 个元素（天然有序），
 * 再一层层把相邻的有序数组合并成更大的有序数组，最终合回整体。
 */
public class MergeSort {

    public static void main(String[] args) {
        int[] arr = {9, 3, 7, 1, 8, 2, 5, 4};

        System.out.println("排序前：" + Arrays.toString(arr));
        mergeSort(arr, 0, arr.length - 1);
        System.out.println("排序后：" + Arrays.toString(arr));

        // 校验结果是否升序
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
     * 归并排序主方法：递归拆分 + 合并。
     *
     * @param arr   待排序数组
     * @param left  当前处理区间的左边界（包含）
     * @param right 当前处理区间的右边界（包含）
     */
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            // 取中点。用 left + (right - left) / 2 而不是 (left + right) / 2，
            // 是为了防止 left + right 过大时整数溢出（和财务系统里防溢出同理）。
            int mid = left + (right - left) / 2;

            // 分治：分别把左半边、右半边排好序
            mergeSort(arr, left,mid );
            mergeSort(arr, mid + 1, right);

            // 合并：把两个已经有序的半边，合并成一个有序区间
            merge(arr, left, mid, right);
        }
        // left == right 时区间只有 1 个元素，天然有序，递归到底自动返回
    }

    /**
     * 合并两个有序区间 [left, mid] 和 [mid+1, right]。
     */
    private static void merge(int[] arr, int left, int mid, int right) {
        // 临时数组用来存放合并结果，大小正好是要合并的区间长度
        int[] temp = new int[right - left + 1];

        int i = left;      // i 指向左半边的起点
        int j = mid + 1;   // j 指向右半边的起点
        int k = 0;         // k 是临时数组的写入位置

        // 两边都还有元素时，每次取较小的那个放进临时数组
        // 用 <= 保证相等元素优先取左边，所以归并排序是稳定排序
        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        // 如果左半边还有剩余，全部拷进去（右半边已取完）
        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        // 如果右半边还有剩余，全部拷进去（左半边已取完）
        while (j <= right) {
            temp[k++] = arr[j++];
        }

        // 把排好序的临时数组写回原数组的对应区间
        for (i = 0; i < temp.length; i++) {
            arr[left + i] = temp[i];
        }
    }
}
