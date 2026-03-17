package com.rick.java.algorithms.problems;

import java.util.Scanner;

/**
 * Author: Rick_Richards
 * 
 * @since 16 mar 2026
 */
/*
 * Reverses a string manually.
 * 
 * This example shows how to work with characters and build a new string step by
 * step.
 */
public class ReversedString {
	Scanner SC = new Scanner(System.in);

	public String userInput() {
		System.out.println("Enter your text and I'll reverse it: ");
		return SC.nextLine();

	}

	public static String reversed(String text) {

		String reversed = "";

		for (int i = text.length() - 1; i >= 0; i--) {
			reversed += text.charAt(i);
		}
		return reversed;
	}

	public static void main(String[] args) {
		ReversedString reversed = new ReversedString();

		String text = reversed.userInput();
		System.out.println("Original Text: " + text);

		System.out.println("Reversed text: " + reversed(text));

	}

}
