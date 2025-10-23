package sorts.bucketsort;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SimpleBasketSort {

    public static void basketSort(int[] arr) {
        int numBaskets = 10;
        List<Integer>[] baskets = new List[numBaskets];

        for (int i = 0; i < arr.length; i++) {
            int m = arr[i] * numBaskets / 1000;
            if (baskets[m] == null) {
                baskets[m] = new ArrayList<>();
            }
            // Вставляем с сортировкой внутрь корзины
            int j = 0;
            while (baskets[m].size() > j && baskets[m].get(j) < arr[i]) {
                j++;
            }
            baskets[m].add(j, arr[i]);
        }
        int index = 0;
        for (List<Integer> basket : baskets) {
            if (basket != null) {
                for (int val : basket) {
                    arr[index++] = val;
                }
            }
        }
    }

    public static void main(String[] args) {
        Random rnd = new Random();
        int N = 20;
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = rnd.nextInt(1000);
        }
        System.out.println("До сортировки:");
        for (int v : arr) System.out.print(v + " ");
        System.out.println();

        basketSort(arr);

        System.out.println("После сортировки:");
        for (int v : arr) System.out.print(v + " ");
        System.out.println();
    }
}

