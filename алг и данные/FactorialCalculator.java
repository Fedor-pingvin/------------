
import java.math.BigInteger;
import java.util.Scanner;

public class FactorialCalculator {

    // Метод для вычисления факториала числа n
    public static BigInteger factorial(int n) {
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("Введите число: ");
        try (Scanner scanner = new Scanner(System.in)){
            int number = scanner.nextInt(); // число, для которого считаем факториал
            BigInteger fact = factorial(number);

            System.out.println("Факториал числа " + number + " = " + fact);
        }
    }
}
