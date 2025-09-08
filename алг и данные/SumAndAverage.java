import java.util.Scanner;

public class SumAndAverage {
    public static void main(String[] args) {
        // Инициализация массива с конкретным размером, но без заданных значений (будет заполнен с клавиатуры)
        int[] numbers = new int[5]; // пример массива из 5 элементов
        
        Scanner scanner = new Scanner(System.in);
        
        // Ввод элементов массива с клавиатуры в цикле for
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Введите элемент #" + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }
        
        // Считаем сумму элементов
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }
        
        // Вычисляем среднее арифметическое
        double average = (double) sum / numbers.length;
        
        // Вывод результата
        System.out.println("Сумма элементов массива: " + sum);
        System.out.println("Среднее арифметическое: " + average);
        
        scanner.close();
    }
}

