import java.util.Scanner;

public class SumAndMin {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

            System.out.print("Введите размер массива: ");
            int size = scanner.nextInt();
            int[] numbers = new int[size];

            // Ввод элементов массива
            for (int i = 0; i < size; i++) {
                System.out.print("Введите элемент #" + (i + 1) + ": ");
                numbers[i] = scanner.nextInt();
            }

            // Сумма с помощью do...while
            int sumDoWhile = 0;
            int index = 0;
            do {
                sumDoWhile += numbers[index];
                index++;
            } while (index < size);

            // Сумма с помощью while
            int sumWhile = 0;
            index = 0;
            while (index < size) {
                sumWhile += numbers[index];
                index++;
            }
        
            // Поиск максимального и минимального элемента
            int max = numbers[0];
            int min = numbers[0];
            for (int i = 1; i < size; i++) {
                if (numbers[i] > max) {
                    max = numbers[i];
                }
                if (numbers[i] < min) {
                    min = numbers[i];
                }
            }

            // Вывод результатов
            System.out.println("Сумма элементов (do...while): " + sumDoWhile);
            System.out.println("Сумма элементов (while): " + sumWhile);
            System.out.println("Максимальный элемент: " + max);
            System.out.println("Минимальный элемент: " + min);
        }
}
}
