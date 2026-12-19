package sxp.test;
public class QuickSortReverse {
    public static void quickSortReverse(int[] arr, int low, int high) {
        if (low < high) {
            int pivot = partition(arr, low, high);
            quickSortReverse(arr, low, pivot - 1); // 对pivot左边的子数组进行快速排序
            quickSortReverse(arr, pivot + 1, high); // 对pivot右边的子数组进行快速排序
        }
    }

    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[high]; // 选择最后一个元素作为基准元素
        int i = low; // i为较小元素的索引
        for (int j = low; j < high; j++) {
            if (arr[j] > pivot) { // 如果当前元素大于基准元素
                // 交换arr[i]和arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
            }
        }
        // 将基准元素放到正确的位置上
        int temp = arr[i];
        arr[i] = arr[high];
        arr[high] = temp;
        return i; // 返回基准元素的索引
    }


    public void testS (){

    }

    public static void main(String[] args) {
        int[] myArray = {1, 8, 12, 15, 133, 15555};
        quickSortReverse(myArray, 0, myArray.length - 1);
        for (int num : myArray) {
            System.out.print(num + " "); // 输出：15555 133 15 12 8 1
        }
    }
}

