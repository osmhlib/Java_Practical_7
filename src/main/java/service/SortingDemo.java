package service;

import model.Title;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SortingDemo {

    public static void sortAnonymous(List<Title> titles) {

        List<Title> sorted = new ArrayList<>(titles);

        sorted.sort(new Comparator<Title>() {
            @Override
            public int compare(Title a, Title b) {
                return Integer.compare(a.getYear(), b.getYear());
            }
        });

        System.out.println("\n=== Anonymous comparator ===");

        for (Title title : sorted) {
            System.out.println(title);
        }
    }

    public static void sortLambda(List<Title> titles) {

        List<Title> sorted = new ArrayList<>(titles);

        sorted.sort(
                (a, b) -> Integer.compare(a.getYear(), b.getYear())
        );

        System.out.println("\n=== Lambda comparator ===");

        for (Title title : sorted) {
            System.out.println(title);
        }
    }

    public static void sortMethodReference(List<Title> titles) {

        List<Title> sorted = new ArrayList<>(titles);

        sorted.sort(Comparator.comparingInt(Title::getYear));

        System.out.println("\n=== Method reference ===");

        for (Title title : sorted) {
            System.out.println(title);
        }
    }

//    public static void countComparisons(List<Title> titles) {
//
//        List<Title> sorted = new ArrayList<>(titles);
//
//        int calls = 0;
//
//        sorted.sort((a, b) -> {
//            calls++;
//            return Integer.compare(a.getYear(), b.getYear());
//        });
//
//        System.out.println("Comparisons: " + calls);
//    }

}