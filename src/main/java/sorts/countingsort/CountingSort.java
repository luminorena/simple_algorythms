package sorts.countingsort;

import java.util.Arrays;

public class CountingSort {
    /*
    используется, когда в массиве только числа, и их разнообразие ограничено несколькими
    разными элементами
     */

    public static void main(String[] args) {
        int[] arr = new int[]{1, 2, 7, 2, 7, 1, 2, 1, 7};
        sort(arr);
        System.out.println(Arrays.toString(arr));
    }

    // Получить максимум в массиве
    private static int findMax(int[] array) {
        int maxValue = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > maxValue) {
                maxValue = array[i];
            }
        }
        return maxValue;
    }

    // Сортировка подсчетом
    public static void sort(int[] array) {
        int maxValue = findMax(array);

        // Массив частот для каждого значения от 0 до maxValue
        int[] count = new int[maxValue + 1];

        // Вспомогательный массив для результата
        int[] sorted = new int[array.length];

        // Подсчёт количества каждого элемента
        for (int value : array) {
            count[value]++;
        }

        // Преобразование частот в позиции (префиксные суммы)
        // Префиксная сумма — это сумма всех элементов массива от начала до текущей позиции включительно.
        int cumulativeCount = 0;
        for (int i = 0; i <= maxValue; i++) {
            cumulativeCount += count[i];
            count[i] = cumulativeCount;
        }

        // Запись элементов в отсортированном порядке, идём справа налево для устойчивости сортировки
        for (int i = array.length - 1; i >= 0; i--) {
            int value = array[i];
            count[value]--;
            sorted[count[value]] = value;
        }

        // Копируем отсортированный результат обратно в исходный массив
        System.arraycopy(sorted, 0, array, 0, array.length);
    }
}
