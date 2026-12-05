package app;

import model.Title;
import java.util.ArrayList;
import java.util.List;
import service.SortingDemo;
import service.StreamDemo;
import service.OptionalDemo;

public class Main {

    public static void main(String[] args) {

        List<Title> titles = new ArrayList<>(List.of(
                new Title(1, "Supernatural", 2005),
                new Title(2, "Dark", 2017),
                new Title(3, "Breaking Bad", 2008),
                new Title(4, "The Boys", 2019),
                new Title(5, "Sherlock", 2010),
                new Title(6, "Arcane", 2021),
                new Title(7, "Lost", 2004),
                new Title(8, "Stranger Things", 2016),
                new Title(9, "Interstellar", 2014),
                new Title(10, "Wednesday", 2022)
        ));

//        for (Title title : titles) {
//            System.out.println(title);
//        }

//        SortingDemo.sortAnonymous(titles);
//        SortingDemo.sortLambda(titles);
//        SortingDemo.sortMethodReference(titles);

        //SortingDemo.countComparisons(titles);

//        List<String> loopResult = StreamDemo.filterWithLoop(titles);
//        List<String> streamResult = StreamDemo.filterWithStream(titles);
//
//        System.out.println("Loop: " + loopResult);
//        System.out.println("Stream: " + streamResult);
//
//        System.out.println("Results are equal: " +
//                loopResult.equals(streamResult));

        //StreamDemo.demonstrateLazy(titles);

        //OptionalDemo.searchMissing(titles);

        OptionalDemo.searchSafely(titles);

    }
}