/**
 *  Java program to demonstrate working Map interface.
 */

package com.mycollections;

import java.util.HashMap;
import java.util.Map;

/**
 *  Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Creating a HashMap.
        Map<Integer, String> myMap = new HashMap<>();

        // Adding elements to myMap.
        myMap.put(1, "Sunday");
        myMap.put(2, "Monday");
        myMap.put(3, "Tuesday");
        myMap.put(4, "Thursday");
        myMap.put(5, "Friday");
        myMap.put(6, "Saturday");

        // Iterating through keys and values of myMap.
        for (Map.Entry elements : myMap.entrySet()) {

            // Printing keys and appropriate values.
            System.out.println("Key: " + elements.getKey() + ", value: " + elements.getValue());

        }

        // Removing all elements from myMap.
        myMap.clear();

        // Checking that map is empty.
        System.out.println("No elements in myMap: " + myMap.isEmpty());

    }
}