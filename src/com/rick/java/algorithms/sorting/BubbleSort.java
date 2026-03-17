package com.rick.java.algorithms.sorting;

/**
 * Author: Rick_Richards
 * 
 * @since 14 mar 2026
 */
/*
 * Simple implementation of Bubble Sort.
 * 
 * The idea is straightforward: we repeatedly compare neighboring elements and
 * swap them if they are in the wrong order.
 * 
 * After each pass, the largest value "bubbles" to the end of the array.
 */

public class BubbleSort {

	public static void bubbleSort(int[] numbers) {
		int n = numbers.length;

		for (int i = 0; i < n - 1; i++) {
			for (int j = 0; j < n - 1; j++) {
				if (numbers[j] > numbers[j + 1]) {
					int temp = numbers[j];
					numbers[j] = numbers[j + 1];
					numbers[j + 1] = temp;
				}
			}
		}
	}

	public static void printArray(int[] numbers) {
		for (int number : numbers) {
			System.out.print(number + " ");
		}
		System.out.println("");
	}

	public static void main(String[] args) {
		int[] numbers = { 12, 45, 99, 1, 9, 73, 69, 5, 20, 10, 50, 89 };
		System.out.println("Original array: ");
		printArray(numbers);

		bubbleSort(numbers);

		System.out.println("Sorted Array");
		printArray(numbers);

	}

}
