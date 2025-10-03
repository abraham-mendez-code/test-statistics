package com.pluralsight.teststatistics;

import java.util.Scanner;

public class TestStatisticsApp {

    /*
        Create a Java application named TestStatistics. Create an array of 10 test scores.
        Print out the following statistics of your test scores:
            - average
            - high score
            - low score
        BONUS: Calculate and display the median value (what is the difference
        between the average and the median).
     */

    public static void main(String[] args) {

        // create scanner object to get test scores
        Scanner input = new Scanner(System.in);

        // create an array with 10 integer elements
        int[] testScores = new int[10];

        // Declare variables to store special scores
        int averageScore = 0;
        int highScore = 0;
        int lowScore = 0;
        int medianScore = 0;

        // variable that temporarily holds a value
        int temp;

        for (int i = 0; i < testScores.length; i++) {
            // print out a message asking for the test scores
            System.out.print("Please enter test score " + (i + 1) + ": ");

            // gets the input as an int
            testScores[i] = input.nextInt();

            // collect the sum of scores and store it in average
            averageScore += testScores[i];

            if (i == 0) {
                highScore = testScores[0];
                lowScore = testScores[0];
                continue;
            }

            if (testScores[i] > highScore) {
                highScore = testScores[i];
            }

            if (testScores[i] < lowScore) {
                lowScore = testScores[i];
            }


        }

        int i = 0;

        // this loop sorts the array from lowest to highest
        // Execute loop as long as i is less than the length of the list,
        // minus one to prevent index error when reaching the end of the list
        while (i < testScores.length - 1) {

            // Check if the current element is larger than the next element
            if (testScores[i] > testScores[i + 1]) {

                // this temporarily stores a value in testScores then swaps it with the next value in the array
                temp = testScores[i];
                testScores[i] = testScores[i + 1];
                testScores[i + 1] = temp;

                // Reset the index and loop
                i = 0;

            } else {
                // otherwise increment i to move on to the next element
                // this element will only increase if the list is properly sorted
                i += 1;
            }

        }

        // calculate the average
        averageScore /= testScores.length;

        // calculate the medianScore
        medianScore = (testScores[4] + testScores[5]) / 2;

        // display output
        System.out.println("Average score: " + averageScore);
        System.out.println("Highest Score: " + highScore);
        System.out.println("Lowest score: " + lowScore);
        System.out.println("Median score: " + medianScore);
        System.out.println("Difference between average and median score: " + Math.abs(averageScore - medianScore));


    }

}
