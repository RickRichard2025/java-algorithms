package com.rick.java.algorithms.sorting;

/**
 * Author: Rick_Richards
 * 
 * @since 14 mar 2026
 */
/*
 * Simple implementation of Selection Sort.
 * 
 * The algorithm repeatedly finds the smallest element from the remaining
 * unsorted portion of the array and places it at the beginning.
 */

public class SelectionSort {
	public static void selectionSort(int[] numbers) {
		int n = numbers.length;

		for (int i = 0; i < n - 1; i++) {
			int minIndex = i;
			for (int j = i + 1; j < n; j++) {
				if (numbers[j] < numbers[minIndex]) {
					minIndex = j;
				}
			}

			int temp = numbers[minIndex];
			numbers[minIndex] = numbers[i];
			numbers[i] = temp;
		}
	}

	public static void printArray(int[] numbers) {

		for (int number : numbers) {
			System.out.print(number + " ");
		}
		System.out.println();
	}

	public static void main(String[] args) {
		int[] numbers = { 12, 73, 79, 1, 9, 10, 100, 5, 69, 50, 40, 20, 25 };
		System.out.println("Original Array: ");
		printArray(numbers);

		selectionSort(numbers);

		System.out.println("Sorted Array");
		printArray(numbers);
	}

}
