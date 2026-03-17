package com.rick.java.algorithms.problems;

/**
 * Author: Rick_Richards
 * 
 * @since 16 mar 2026
 */
/*
Checks if a word is a palindrome.

A palindrome is a word that reads the same
forward and backward.

Example:
"madam" -> palindrome
"java" -> not a palindrome
*/

import java.util.Scanner;

public class PalindromeCheck {
	static Scanner SC = new Scanner(System.in);

	public String askInput() {
		System.out.println("Enter a word and I'll let you know if it's palindrome or not: ");
		return SC.nextLine();
	}

	public static boolean isPalindrome(String text) {

		text = text.toLowerCase();

		int left = 0;
		int right = text.length() - 1;

		while (left < right) {
			if (text.charAt(left) != text.charAt(right)) {
				return false;

			}
			left++;
			right--;
		}
		return true;

	}

	public static void main(String[] args) {

		PalindromeCheck palindrome = new PalindromeCheck();

		String text = palindrome.askInput();

		if (isPalindrome(text)) {
			System.out.println(text + " is palindrome");
		} else {
			System.out.println(text + " isn't palindrome");
		}

		SC.close();
	}

}
