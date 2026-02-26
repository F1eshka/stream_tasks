package stream_tasks;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class GradeAnalyzer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введіть оцінки через кому:");
        String input = scanner.nextLine();

        try {
            List<Integer> grades = Arrays.stream(input.split(","))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());

            List<Integer> passingGrades = grades.stream()
                    .filter(g -> g >= 60)
                    .distinct()
                    .sorted(Comparator.reverseOrder())
                    .collect(Collectors.toList());

            long passingCount = passingGrades.stream().count();

            List<Integer> top3 = passingGrades.stream()
                    .limit(3)
                    .collect(Collectors.toList());

            double average = passingGrades.stream()
                    .mapToInt(Integer::intValue)
                    .average()
                    .orElse(0.0);

            boolean hasExcellent = passingGrades.stream()
                    .anyMatch(g -> g >= 90);

            System.out.println("Кількість прохідних оцінок: " + passingCount);
            System.out.println("Топ-3 найвищі оцінки: " + top3);
            System.out.println("Середній бал: " + average);
            System.out.println("Чи є хоча б одна відмінна оцінка (>= 90): " + (hasExcellent ? "Так" : "Ні"));

        } catch (NumberFormatException e) {
            System.out.println("Помилка вводу: переконайтеся, що ви ввели тільки числа, розділені комою.");
        }
    }
}