package org.example;
import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final double step = 3;

        //1.Заполнить массив числовыми данными по принципу добаления 3 к предыдущему
        int[] numbers = new int[5];

        System.out.print("Введите первое число массива: ");
        int startValue = scanner.nextInt();

        //int startValue = 5;
        for (int i = 0; i < 5; i++) {
            if (i == 0) {
                numbers[i] = startValue;
            } else{
                numbers[i] = startValue + 3;
                startValue = numbers[i];
            }
            System.out.println(numbers[i]);
        }

        //2. Определить, какое из чисел массива максимальное.
        Arrays.sort(numbers);
        int max = numbers[numbers.length - 1];
        System.out.print("Максимальное число: " + max);

    }
}