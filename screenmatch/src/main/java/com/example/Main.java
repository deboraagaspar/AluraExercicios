package com.example;

public class Main {
    public static void main(String[] args) {
        Movie theHangover = new Movie();
        theHangover.name = "The Hangover";
        theHangover.yearOfRelease = 1999;
        theHangover.durationInMinutes = 120;

        theHangover.showTechnical();
        theHangover.evaluates(8);
        theHangover.evaluates(5);
        theHangover.evaluates(10);
        System.out.println("Sum of ratings: " + theHangover.sumOfRatings); // Soma das avaliaçoes;
        System.out.println("Total Reviews: " + theHangover.totalReviews);
        System.out.println(theHangover.getsTheAverage());

    }
}