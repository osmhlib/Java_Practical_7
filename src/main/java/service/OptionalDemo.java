package service;

import model.Title;
import java.util.List;
import java.util.Optional;

public class OptionalDemo {

    public static void searchMissing(List<Title> titles) {

        Optional<Title> found = titles.stream()
                .filter(t -> t.getYear() < 1950)
                .findFirst();

        System.out.println("Search result: " + found);

        System.out.println(found.get());
    }

    public static void searchSafely(List<Title> titles) {

        String missing = titles.stream()
                .filter(t -> t.getYear() < 1950)
                .findFirst()
                .map(Title::getName)
                .orElse("Not found");

        String existing = titles.stream()
                .filter(t -> t.getYear() > 2015)
                .findFirst()
                .map(Title::getName)
                .orElse("Not found");

        System.out.println("Missing title: " + missing);
        System.out.println("Existing title: " + existing);
    }
}