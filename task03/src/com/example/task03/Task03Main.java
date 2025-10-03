package com.example.task03;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.*;

public class Task03Main {

    public static void main(String[] args) throws IOException {

        List<Set<String>> anagrams = findAnagrams(new FileInputStream("task03/resources/singular.txt"), Charset.forName("windows-1251"));
        for (Set<String> anagram : anagrams) {
            System.out.println(anagram);
        }

    }

    public static List<Set<String>> findAnagrams(InputStream inputStream, Charset charset) {

        try (Scanner scanner = new Scanner(inputStream, charset)) {
            Map<String, Set<String>> map = new HashMap<>();
            while (scanner.hasNextLine()) {
                // Приведение к нижнему регистру, проверка на русские буквы и длину слова больше трёх.
                String out = scanner.nextLine().toLowerCase();
                if (out.length() < 3 || !out.matches("[а-яё]+")) {
                    continue;
                }
                // Создание и сортировка массива char'ов из каждого слова.
                char[] charArr = out.toCharArray();
                Arrays.sort(charArr);
                // Создание ключа по отсортированному массиву char'ов.
                String key = new String(charArr);
                // Если такого ключа нет, создаёт TreeSet и помещает его map под ключом key, иначе возвращает
                // существующее значение.
                map.computeIfAbsent(key, k -> new TreeSet<>()).add(out);
            }

            // Добавление в результат групп, размер которых больше чем 2.
            List<Set<String>> result = new ArrayList<>();
            for (Set<String> group : map.values()) {
                if (group.size() >= 2) {
                    result.add(group);
                }
            }
            result.sort(Comparator.comparing(set -> set.iterator().next()));
            return result;
        }
    }
}
