public class HarmonicSeries {
    public static void main(String[] args) {
        System.out.println("Первые 10 чисел гармонического ряда:");

        for (int i = 1; i <= 10; i++) {
            double value = 1.0 / i;
            // Форматируем вывод: два знака после запятой
            System.out.printf("1/%d = %.2f%n", i, value);
        }
    }
}
