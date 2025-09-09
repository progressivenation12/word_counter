package org.karasev.tech;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Пример: hello world qwerty world; n = 2;");
        System.out.print("Введите строку: ");

        try (Scanner scanner = new Scanner(System.in)) {
            String input = scanner.nextLine();
            String[] splitLine = input.split(";");

            if (splitLine.length != 2) {
                System.out.println("Ошибка: Неверный формат ввода. Ожидается формат 'текст; n = число;'");
                return;
            }
            String text = splitLine[0].trim();
            int n = Integer.parseInt(input.split(";")[1].trim().split(" = ")[1]);

            Map<String, Integer> wordCount = new HashMap<>();

            for (String word : text.split(" ")) {
                wordCount.merge(word, 1, Integer::sum);
            }

            List<String> uniqueWords = wordCount.entrySet().stream()
                    .filter(entry -> entry.getValue() == n)
                    .map(Map.Entry::getKey)
                    .toList();

            if (uniqueWords.isEmpty()) {
                System.out.println("Результат: Нет слов, которые встречаются " + n + " раз(а).");
            } else {
                uniqueWords.forEach(word -> System.out.printf("Результат: %s\n", word));
            }

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}

