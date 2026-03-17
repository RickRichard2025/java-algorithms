package com.rick.java.algorithms.search;

/**
 * Author: Rick_Richards
 * 
 * @since 14 mar 2026
 */
/*
 * Binary Search example.
 * 
 * This algorithm works only on sorted arrays. Instead of checking every
 * element, it repeatedly divides the search range in half.
 * 
 * This makes it much faster than linear search for large collections of data.
 */
public class BinarySearch {

	public static int binarySearch(int[] numbersbi, int target) {
		int left = 0;
		int right = numbersbi.length - 1;

		while (left < right) {
			int middle = (left + right) / 2;

			if (numbersbi[middle] == target) {
				return middle;
			}
			if (numbersbi[middle] < target) {
				left = middle + 1;
			} else {
				right = middle - 1;
			}
		}
		return -1;
	}

	public static void main(String[] args) {

		int[] numbers = { 10, 20, 30, 40, 50, 60, 70, 80, 90, 100 };
		int target = 80;

		int result = binarySearch(numbers, target);

		if (result != -1) {
			System.out.println("Valu found at index: " + result);
		} else {
			System.out.println("Value no found. ");
		}

	}

}
