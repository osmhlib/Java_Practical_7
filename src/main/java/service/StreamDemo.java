package service;

import model.Title;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class StreamDemo {

    public static List<String> filterWithLoop(List<Title> titles) {

        List<String> names = new ArrayList<>();

        for (Title title : titles) {
            if (title.getYear() > 2015) {
                names.add(title.getName());
            }
        }

        return names;
    }

    public static List<String> filterWithStream(List<Title> titles) {

        return titles.stream()
                .filter(t -> t.getYear() > 2015)
                .map(Title::getName)
                .toList();
    }

    public static void demonstrateLazy(List<Title> titles) {

        Stream<String> stream = titles.stream()
                .peek(t -> System.out.println("Peek: " + t))
                .filter(t -> t.getYear() > 2015)
                .map(Title::getName);

        System.out.println("Pipeline created");

        List<String> result = stream.toList();

        System.out.println("Result: " + result);
    }
}