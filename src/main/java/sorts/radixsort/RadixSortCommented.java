package sorts.radixsort;

/*
    по факту, это как несколько запусков CountingSort, но для больших чисел по размеру и для большего кол-ва
    чисел по диапазону
     */

public class RadixSortCommented {

    public static void sort(int[] array) {
        final int base = 10;         // Основание системы счисления (десятичная)
        final int digitCount = 3;    // Количество разрядов (максимальное количество цифр в числе)

        int[] tempArray = new int[array.length]; // Вспомогательный массив для сортировки
        int divisor = 1;             // Делитель для выделения цифры текущего разряда

        for (int digit = 0; digit < digitCount; digit++) {
            int[] count = new int[base]; // Массив подсчета количества цифр для текущего разряда

            // Подсчет количества вхождений каждой цифры в разряде
            for (int value : array) {
                int digitValue = (value / divisor) % base;
                count[digitValue]++;

            }

            // Преобразуем счетчик в префиксные суммы для позиционирования
            int cumulativeSum = 0;
            for (int i = 0; i < base; i++) {
                cumulativeSum += count[i];
                count[i] = cumulativeSum;
            }

            // Заполняем вспомогательный массив справа налево для устойчивости
            for (int i = array.length - 1; i >= 0; i--) {
                int digitValue = (array[i] / divisor) % base;
                count[digitValue]--;
                tempArray[count[digitValue]] = array[i];
            }

            // Копируем отсортированные данные по текущему разряду обратно в основной массив
            System.arraycopy(tempArray, 0, array, 0, array.length);

            divisor *= base; // Переходим к следующему разряду
        }

    }

    public static void main(String[] args) {
        int[] arr = {100, 200, 120, 152, 999, 798, 871, 290, 111, 666, 700};
        sort(arr);
        System.out.println("Отсортированный массив: " + java.util.Arrays.toString(arr));

    }
}


