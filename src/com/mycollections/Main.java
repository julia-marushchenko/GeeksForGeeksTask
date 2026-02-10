/**
 *  Task from GeeksForGeeks: Given an array A of size N. The elements of the array consist of positive integers.
 *  You have to find the largest element with minimum frequency.
 */

package com.mycollections;

import java.util.Map;
import java.util.TreeMap;

// Main class.
public class Main {

    // Method to find maximum element with the lowest frequency.
    public static int largButMinFreq(int arr[], int n) {

        // Creating an empty map.
        TreeMap<Integer, Integer> myMap = new TreeMap<>();

        // Creating number to store frequency.
        int value = 0;

        // Iterating through array and adding elements to Map with key of element and value of frequency of occurrence.
        for (int i = 0; i < n; i++) {

            // First element.
            if (i == 0) {

                // Adding element with frequency value.
                myMap.put(arr[i], 1);

            }

            // Next elements.
            if (myMap.containsKey(arr[i])) {

                // Incrising value by 1.
                value = myMap.get(arr[i]) + 1;

                // Adding element with frequency value.
                myMap.put(arr[i], value);

            } else {

                // Adding element with frequency value.
                myMap.put(arr[i], 1);

            }
        }

        int number = 0;
        int frequency = 0;

        int iteration = 0;

        // Iterating through Map and looking for maximum element in keys with the lowest value.
        for (Map.Entry elements : myMap.entrySet()) {

            // If first element.
            if (iteration == 0) {
                number = (int) elements.getKey();
                frequency = (int)elements.getValue();
                iteration++;
            }

            // Condition if map s not empty to compare elements to find maximum one.
            if ((int)elements.getKey() > number && (int)elements.getValue() < frequency) {
                number = (int)elements.getKey();
                frequency = (int)elements.getValue();
                iteration++;
            }
        }

        // Return statement.
        return number;
    }

    // Main method to drive java program.
    public static void main(String[] args) {

        // Creating the array.
        int[] arr = {2, 50, 2, 5, 5, 30, 25};

        // Calling largButMinFreq() method.
        System.out.println(largButMinFreq(arr, 7));

    }
}