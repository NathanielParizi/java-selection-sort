import java.util.Arrays;

public final class SelectionSort {
    private static void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    public static void sort(int[] a) {
        for (int i = 0; i < a.length; i++) {
            int smallest = i;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] < a[smallest]) smallest = j;
            }
            swap(a, i, smallest);
        }
    }

    public static void main(String[] args) {
        int[] values = {5, -2, 4, 4, 0};
        sort(values);
        System.out.println(Arrays.toString(values));
    }
}
