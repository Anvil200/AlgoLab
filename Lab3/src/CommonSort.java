import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CommonSort {
    private static <T extends Comparable<T>> void slice(List<T> list, int start, int end) {
        if (end - start < 2) {
            return;
        }
        int middle = (start + end) / 2;

        slice(list, start, middle);
        slice(list, middle, end);

        merge(list, start, middle, end);
    }

    private static <T extends Comparable<T>> void merge(List<T> list, int start, int middle, int end) {
        List<T> copy = new ArrayList<>(list);

        int i = start;
        int j = middle;

        for (int k = start; k < end; k++) {
            if (i < middle && j < end) {
                if (copy.get(i).compareTo(copy.get(j)) < 0) {
                    list.set(k, copy.get(i++));
                } else {
                    list.set(k, copy.get(j++));
                }
            } else if (i < middle) {
                list.set(k, copy.get(i++));
            } else {
                list.set(k, copy.get(j++));
            }
        }
    }

    public static  <T extends Comparable<T>> void sort(List<T> list) {
        slice(list, 0, list.size());
    }

    public static <T extends Comparable<T>> void sort(T[] array) {
        sort(Arrays.asList(array));
    }

}
