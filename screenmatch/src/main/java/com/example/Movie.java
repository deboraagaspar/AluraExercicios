package com.example;

public class Movie {
    String name;
    int yearOfRelease;
    boolean includedInThePlan;
    double sumOfRatings; // soma das avaliações;
    int totalReviews;
    int durationInMinutes;

    void showTechnical() {
        System.out.println("\nName: " + this.name);
        System.out.println("Year of release: " + this.yearOfRelease);
       
    }

    void evaluates(double note) {
        sumOfRatings += note;
        totalReviews++;
    }

    double getsTheAverage() {
        return sumOfRatings / totalReviews;
    }

}

