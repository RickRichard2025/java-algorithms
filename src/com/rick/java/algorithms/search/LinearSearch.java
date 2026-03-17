package com.rick.java.algorithms.search;

/**
 * Author: Rick_Richards
 * 
 * @since 14 mar 2026
 */
/*
 * Simple example of Linear Search.
 * 
 * This algorithm checks each element in the array one by one until the target
 * value is found.
 * 
 * It works on both sorted and unsorted arrays, but it can be slow for very
 * large datasets.
 */

public class LinearSearch {

	public static int linearSearch(int[] numbers, int target) {
		for (int i = 0; i < numbers.length; i++) {
			if (numbers[i] == target) {
				return i; // return the index where the value was found
			}
		}

		return -1;

	}

	public static void main(String[] args) {

		int[] numbers = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
		int target = 10;

		int result = linearSearch(numbers, target);

		if (result != -1) {
			System.out.println("Value found at index: " + result);
		} else {
			System.out.println("Value no found.");
		}

	}

}

//In this example we check position by position until the target is found